package io.sentry.android.replay.util;

import android.graphics.Bitmap;
import android.graphics.Paint;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class c extends Lambda implements Function0 {

    /* renamed from: d, reason: collision with root package name */
    public static final c f48945d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f48946e;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f48947c;

    static {
        int i10 = 0;
        f48945d = new c(i10, 0);
        f48946e = new c(i10, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i10, int i11) {
        super(i10);
        this.f48947c = i11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f48947c) {
            case 0:
                return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            default:
                return new Paint();
        }
    }
}
