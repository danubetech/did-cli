package com.danubetech.did.cli.util;

import com.danubetech.did.cli.config.Api;

import java.util.Map;

public class OperationStateUtil {

    public static Object operationStateFromOperationStateString(String stringOperationState) {
        try {
            return Api.fromJson(stringOperationState, Map.class);
        } catch (IllegalArgumentException ex) {
            return stringOperationState;
        }
    }
}
