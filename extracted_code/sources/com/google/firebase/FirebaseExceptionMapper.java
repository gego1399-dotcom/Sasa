package com.google.firebase;

import Dd.b;
import Dd.h;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.StatusExceptionMapper;

/* loaded from: classes3.dex */
public class FirebaseExceptionMapper implements StatusExceptionMapper {
    @Override // com.google.android.gms.common.api.internal.StatusExceptionMapper
    public final Exception getException(Status status) {
        int i10 = status.f28743a;
        int i11 = status.f28743a;
        String str = status.f28744b;
        if (i10 == 8) {
            if (str == null) {
                str = CommonStatusCodes.a(i11);
            }
            return new h(str);
        }
        if (str == null) {
            str = CommonStatusCodes.a(i11);
        }
        return new b(str);
    }
}
