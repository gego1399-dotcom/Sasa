package org.chromium.net.impl.proto;

import com.google.protobuf.N;
import com.google.protobuf.O;
import com.google.protobuf.P;

/* loaded from: classes4.dex */
public enum ProxyScheme implements N {
    DIRECT(0),
    HTTP(1),
    HTTPS(2);

    public static final int DIRECT_VALUE = 0;
    public static final int HTTPS_VALUE = 2;
    public static final int HTTP_VALUE = 1;
    private static final O internalValueMap = new O() { // from class: org.chromium.net.impl.proto.ProxyScheme.1
        public ProxyScheme findValueByNumber(int i10) {
            return ProxyScheme.forNumber(i10);
        }
    };
    private final int value;

    public static final class ProxySchemeVerifier implements P {
        static final P INSTANCE = new ProxySchemeVerifier();

        private ProxySchemeVerifier() {
        }

        @Override // com.google.protobuf.P
        public boolean isInRange(int i10) {
            return ProxyScheme.forNumber(i10) != null;
        }
    }

    ProxyScheme(int i10) {
        this.value = i10;
    }

    public static ProxyScheme forNumber(int i10) {
        if (i10 == 0) {
            return DIRECT;
        }
        if (i10 == 1) {
            return HTTP;
        }
        if (i10 != 2) {
            return null;
        }
        return HTTPS;
    }

    public static O internalGetValueMap() {
        return internalValueMap;
    }

    public static P internalGetVerifier() {
        return ProxySchemeVerifier.INSTANCE;
    }

    @Override // com.google.protobuf.N
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static ProxyScheme valueOf(int i10) {
        return forNumber(i10);
    }
}
