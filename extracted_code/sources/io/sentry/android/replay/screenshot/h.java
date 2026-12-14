package io.sentry.android.replay.screenshot;

import android.graphics.Canvas;
import android.graphics.Matrix;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class h extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f48901c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f48902d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(i iVar, int i10) {
        super(0);
        this.f48901c = i10;
        this.f48902d = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f48901c) {
            case 0:
                Matrix matrix = new Matrix();
                i iVar = this.f48902d;
                matrix.preScale(iVar.f48905c.getScaleFactorX(), iVar.f48905c.getScaleFactorY());
                return matrix;
            default:
                return new Canvas(this.f48902d.f48910h);
        }
    }
}
