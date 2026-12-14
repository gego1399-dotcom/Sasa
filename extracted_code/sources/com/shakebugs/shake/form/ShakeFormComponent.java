package com.shakebugs.shake.form;

import Ne.a;
import Ne.c;
import com.shakebugs.shake.internal.c6;
import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/shakebugs/shake/form/ShakeFormComponent;", "", "type", "", User.JsonKeys.ID, "", "(Ljava/lang/String;I)V", "getId", "()I", "getType", "()Ljava/lang/String;", "shake_productionRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public class ShakeFormComponent {
    private final int id;

    @a
    @c("type")
    private final String type;

    public ShakeFormComponent(String type, int i10) {
        Intrinsics.d(type, "type");
        this.type = type;
        this.id = i10;
    }

    public final int getId() {
        return this.id;
    }

    public final String getType() {
        return this.type;
    }

    public /* synthetic */ ShakeFormComponent(String str, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? c6.f40372a.a() : i10);
    }
}
