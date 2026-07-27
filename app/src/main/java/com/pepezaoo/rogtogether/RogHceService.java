package com.pepezaoo.rogtogether;

import android.nfc.cardemulation.HostApduService;
import android.os.Bundle;
import android.util.Log;

import java.security.SecureRandom;
import java.util.Arrays;

public class RogHceService extends HostApduService {

    private static final String TAG = "RogHceService";

    private static final byte[] STATUS_OK = hexToBytes("9000");
    private static final byte[] STATUS_FAILED = hexToBytes("6F00");

    private static final byte[] SELECT_AID =
            hexToBytes("00A4040007A0000002471001");

    private final SecureRandom random = new SecureRandom();

    private byte[] currentAndroidId = generateAndroidIdPayload();

    @Override
    public byte[] processCommandApdu(byte[] commandApdu, Bundle extras) {
        if (commandApdu == null || commandApdu.length < 2) {
            return STATUS_FAILED;
        }

        Log.d(TAG, "APDU received: " + bytesToHex(commandApdu));

        int instruction = commandApdu[1] & 0xFF;

        switch (instruction) {
            case 0xA4:
                if (Arrays.equals(commandApdu, SELECT_AID)) {
                    currentAndroidId = generateAndroidIdPayload();
                    Log.d(TAG, "SELECT AID success");
                    return STATUS_OK;
                }
                return STATUS_FAILED;

            case 0xB0:
                Log.d(TAG, "READ BINARY: " + bytesToHex(currentAndroidId));
                return concat(currentAndroidId, STATUS_OK);

            case 0xD0:
                Log.d(TAG, "WRITE BINARY success");
                return STATUS_OK;

            default:
                Log.d(TAG, "Unknown instruction: " + instruction);
                return STATUS_FAILED;
        }
    }

    @Override
    public void onDeactivated(int reason) {
        Log.d(TAG, "NFC deactivated. Reason: " + reason);
    }

    private byte[] generateAndroidIdPayload() {
        byte[] payload = new byte[10];

        byte[] id = new byte[8];
        random.nextBytes(id);

        System.arraycopy(id, 0, payload, 0, id.length);

        payload[8] = 0x00;
        payload[9] = 0x00;

        return payload;
    }

    private static byte[] concat(byte[] first, byte[] second) {
        byte[] result = new byte[first.length + second.length];
        System.arraycopy(first, 0, result, 0, first.length);
        System.arraycopy(second, 0, result, first.length, second.length);
        return result;
    }

    private static byte[] hexToBytes(String value) {
        int length = value.length();
        byte[] result = new byte[length / 2];

        for (int i = 0; i < length; i += 2) {
            result[i / 2] = (byte) Integer.parseInt(
                    value.substring(i, i + 2),
                    16
            );
        }

        return result;
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder builder = new StringBuilder();

        for (byte value : bytes) {
            builder.append(String.format("%02X", value));
        }

        return builder.toString();
    }
}
