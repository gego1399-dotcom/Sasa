package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.Attachment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.n2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2771n2 extends C2747h2 {

    /* renamed from: c, reason: collision with root package name */
    private final Attachment f40860c;

    public /* synthetic */ C2771n2(String str, Attachment attachment, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, attachment, (i11 & 4) != 0 ? 2 : i10);
    }

    public final Attachment c() {
        return this.f40860c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(C2771n2.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.b(obj, "null cannot be cast to non-null type com.shakebugs.shake.internal.ui.newticket.components.files.FilesVideoItem");
        return Intrinsics.areEqual(this.f40860c, ((C2771n2) obj).f40860c);
    }

    public int hashCode() {
        return this.f40860c.hashCode();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2771n2(String id2, Attachment attachment, int i10) {
        super(id2, i10);
        Intrinsics.d(id2, "id");
        Intrinsics.d(attachment, "attachment");
        this.f40860c = attachment;
    }
}
