package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.ChatMessage;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.c0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2725c0 {
    public final C2721b0 a(ChatMessage message, Function1 onPressed) {
        Intrinsics.d(message, "message");
        Intrinsics.d(onPressed, "onPressed");
        String id2 = message.getId();
        String str = id2 == null ? "" : id2;
        String body = message.getBody();
        String str2 = body == null ? "" : body;
        String timestamp = message.getTimestamp();
        String str3 = timestamp == null ? "" : timestamp;
        Boolean failed = message.getFailed();
        boolean booleanValue = failed != null ? failed.booleanValue() : false;
        String body2 = message.getBody();
        return new C2721b0(str, str2, str3, false, booleanValue, null, false, onPressed, body2 != null ? body2.hashCode() : 0, null, 616, null);
    }
}
