package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.ChatMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.z, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2810z {
    public final C2807y a(ChatMessage message) {
        Intrinsics.d(message, "message");
        String body = message.getBody();
        if (body == null) {
            body = "";
        }
        String timestamp = message.getTimestamp();
        if (timestamp == null) {
            timestamp = "";
        }
        String body2 = message.getBody();
        return new C2807y(body, timestamp, false, false, body2 != null ? body2.hashCode() : 0, null, 44, null);
    }
}
