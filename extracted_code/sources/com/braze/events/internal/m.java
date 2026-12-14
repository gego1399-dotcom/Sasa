package com.braze.events.internal;

import com.braze.models.inappmessage.IInAppMessage;
import com.braze.support.JsonUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.triggers.events.b f24528a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.triggers.actions.h f24529b;

    /* renamed from: c, reason: collision with root package name */
    public final IInAppMessage f24530c;

    /* renamed from: d, reason: collision with root package name */
    public final String f24531d;

    public m(com.braze.triggers.events.b triggerEvent, com.braze.triggers.actions.h triggeredAction, IInAppMessage inAppMessage, String str) {
        Intrinsics.d(triggerEvent, "triggerEvent");
        Intrinsics.d(triggeredAction, "triggeredAction");
        Intrinsics.d(inAppMessage, "inAppMessage");
        this.f24528a = triggerEvent;
        this.f24529b = triggeredAction;
        this.f24530c = inAppMessage;
        this.f24531d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.areEqual(this.f24528a, mVar.f24528a) && Intrinsics.areEqual(this.f24529b, mVar.f24529b) && Intrinsics.areEqual(this.f24530c, mVar.f24530c) && Intrinsics.areEqual(this.f24531d, mVar.f24531d);
    }

    public final int hashCode() {
        int hashCode = (this.f24530c.hashCode() + ((this.f24529b.hashCode() + (this.f24528a.hashCode() * 31)) * 31)) * 31;
        String str = this.f24531d;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String prettyPrintedString = JsonUtils.getPrettyPrintedString(this.f24530c.getKey());
        String c2 = this.f24529b.c();
        com.braze.triggers.events.b bVar = this.f24528a;
        String str = this.f24531d;
        StringBuilder p10 = j0.f.p("\n             ", prettyPrintedString, "\n             Triggered Action Id: ", c2, "\n             Trigger Event: ");
        p10.append(bVar);
        p10.append("\n             User Id: ");
        p10.append(str);
        p10.append("\n        ");
        return kotlin.text.l.Y0(p10.toString());
    }
}
