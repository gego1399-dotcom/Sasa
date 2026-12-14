package com.fingerprintjs.android.fpjs_pro_internal;

import android.os.Environment;
import android.os.StatFs;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/os/StatFs;", "b", "()Landroid/os/StatFs;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class J extends Lambda implements Function0<StatFs> {

    /* renamed from: c, reason: collision with root package name */
    public static final J f27202c = new J(0);

    /* renamed from: d, reason: collision with root package name */
    public static int f27203d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27204e = 1;

    public J() {
        super(0);
    }

    public final StatFs b() {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(new StatFs(Environment.getRootDirectory().getAbsolutePath()));
            int i10 = f27203d;
            f27204e = ((i10 ^ 89) + ((i10 & 89) << 1)) % 128;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m72isFailureimpl(m66constructorimpl)) {
            int i11 = f27204e;
            int i12 = (i11 ^ 37) + ((i11 & 37) << 1);
            f27203d = i12 % 128;
            m66constructorimpl = null;
            if (i12 % 2 != 0) {
                throw null;
            }
        } else {
            int i13 = f27203d;
            f27204e = ((i13 & 69) + (i13 | 69)) % 128;
        }
        StatFs statFs = (StatFs) m66constructorimpl;
        int i14 = f27203d;
        int i15 = (i14 & 113) + (i14 | 113);
        f27204e = i15 % 128;
        if (i15 % 2 == 0) {
            int i16 = 59 / 0;
        }
        return statFs;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ StatFs invoke() {
        f27204e = (f27203d + 29) % 128;
        StatFs b7 = b();
        f27203d = (f27204e + 75) % 128;
        return b7;
    }
}
