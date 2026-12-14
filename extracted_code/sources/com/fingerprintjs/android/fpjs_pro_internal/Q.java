package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.google.android.gms.location.LocationRequest;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/os/StatFs;", "b", "()Landroid/os/StatFs;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class Q extends Lambda implements Function0<StatFs> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27748d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27749e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f27750c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(Context context) {
        super(0);
        this.f27750c = context;
    }

    public final StatFs b() {
        Object m66constructorimpl;
        Object m66constructorimpl2;
        int i10 = f27748d;
        f27749e = ((i10 ^ 17) + ((i10 & 17) << 1)) % 128;
        if (!Intrinsics.areEqual(Environment.getExternalStorageState(), "mounted")) {
            f27748d = (f27749e + 69) % 128;
            if (!Intrinsics.areEqual(Environment.getExternalStorageState(), "mounted_ro")) {
                return null;
            }
        }
        Context context = this.f27750c;
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(context.getExternalCacheDir());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m72isFailureimpl(m66constructorimpl)) {
            m66constructorimpl = null;
        }
        File file = (File) m66constructorimpl;
        if (file != null) {
            int i11 = f27749e;
            int i12 = ((i11 | 13) << 1) - (i11 ^ 13);
            f27748d = i12 % 128;
            if (i12 % 2 != 0) {
                file.exists();
                throw null;
            }
            if (file.exists()) {
                f27749e = (f27748d + 35) % 128;
                if (file.canRead()) {
                    try {
                        m66constructorimpl2 = Result.m66constructorimpl(new StatFs(file.getAbsolutePath()));
                        int i13 = f27749e;
                        f27748d = ((i13 ^ 49) + ((i13 & 49) << 1)) % 128;
                    } catch (Throwable th3) {
                        Result.Companion companion3 = Result.INSTANCE;
                        m66constructorimpl2 = Result.m66constructorimpl(ResultKt.createFailure(th3));
                    }
                    if (Result.m72isFailureimpl(m66constructorimpl2)) {
                        int i14 = f27748d;
                        int i15 = (i14 ^ 69) + ((i14 & 69) << 1);
                        f27749e = i15 % 128;
                        if (i15 % 2 == 0) {
                            throw null;
                        }
                        m66constructorimpl2 = null;
                    }
                    StatFs statFs = (StatFs) m66constructorimpl2;
                    int i16 = f27748d + LocationRequest.PRIORITY_NO_POWER;
                    f27749e = i16 % 128;
                    if (i16 % 2 != 0) {
                        return statFs;
                    }
                    throw null;
                }
            }
        }
        f27749e = (f27748d + 89) % 128;
        return null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ StatFs invoke() {
        f27748d = (f27749e + 59) % 128;
        StatFs b7 = b();
        int i10 = f27749e;
        f27748d = ((i10 ^ 57) + ((i10 & 57) << 1)) % 128;
        return b7;
    }
}
