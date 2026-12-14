package com.shakebugs.shake.internal;

import android.view.View;
import com.shakebugs.shake.internal.shake.theme.ShakeThemeLoader;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.q0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC2781q0 extends androidx.recyclerview.widget.G0 {

    /* renamed from: a, reason: collision with root package name */
    private final ShakeThemeLoader f40992a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2781q0(View itemView) {
        super(itemView);
        Intrinsics.d(itemView, "itemView");
        this.f40992a = t7.P();
    }

    public abstract void a();

    public final ShakeThemeLoader b() {
        return this.f40992a;
    }
}
