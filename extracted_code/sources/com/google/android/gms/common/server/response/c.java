package com.google.android.gms.common.server.response;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.io.BufferedReader;

/* loaded from: classes3.dex */
public final class c implements i {
    @Override // com.google.android.gms.common.server.response.i
    public final Object a(FastParser fastParser, BufferedReader bufferedReader) {
        char[] cArr = fastParser.f29198c;
        int l10 = fastParser.l(bufferedReader, cArr);
        return Float.valueOf(l10 == 0 ? BitmapDescriptorFactory.HUE_RED : Float.parseFloat(new String(cArr, 0, l10)));
    }
}
