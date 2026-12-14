package com.shakebugs.shake.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.c2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2727c2 extends C2747h2 {
    public /* synthetic */ C2727c2(String str, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2727c2(String id2, int i10) {
        super(id2, i10);
        Intrinsics.d(id2, "id");
    }
}
