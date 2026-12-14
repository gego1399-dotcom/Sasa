package com.google.android.gms.common.server.response;

import java.io.BufferedReader;

/* loaded from: classes3.dex */
public final class d implements i {
    @Override // com.google.android.gms.common.server.response.i
    public final Object a(FastParser fastParser, BufferedReader bufferedReader) {
        char[] cArr = fastParser.f29198c;
        int l10 = fastParser.l(bufferedReader, cArr);
        return Double.valueOf(l10 == 0 ? 0.0d : Double.parseDouble(new String(cArr, 0, l10)));
    }
}
