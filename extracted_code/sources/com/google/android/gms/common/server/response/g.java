package com.google.android.gms.common.server.response;

import java.io.BufferedReader;
import java.math.BigInteger;

/* loaded from: classes3.dex */
public final class g implements i {
    @Override // com.google.android.gms.common.server.response.i
    public final Object a(FastParser fastParser, BufferedReader bufferedReader) {
        char[] cArr = fastParser.f29198c;
        int l10 = fastParser.l(bufferedReader, cArr);
        if (l10 == 0) {
            return null;
        }
        return new BigInteger(new String(cArr, 0, l10));
    }
}
