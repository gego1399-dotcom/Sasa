package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.Attachment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.f2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2739f2 extends C2747h2 {

    /* renamed from: c, reason: collision with root package name */
    private final Attachment f40498c;

    public /* synthetic */ C2739f2(String str, Attachment attachment, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, attachment, (i11 & 4) != 0 ? 1 : i10);
    }

    public final Attachment c() {
        return this.f40498c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(C2739f2.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.b(obj, "null cannot be cast to non-null type com.shakebugs.shake.internal.ui.newticket.components.files.FilesImageItem");
        return Intrinsics.areEqual(this.f40498c, ((C2739f2) obj).f40498c);
    }

    public int hashCode() {
        return this.f40498c.hashCode();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2739f2(String id2, Attachment attachment, int i10) {
        super(id2, i10);
        Intrinsics.d(id2, "id");
        Intrinsics.d(attachment, "attachment");
        this.f40498c = attachment;
    }
}
