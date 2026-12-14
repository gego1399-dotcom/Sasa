package com.shakebugs.shake.internal;

import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lj.AbstractC4167b;
import lj.C4166a;
import uj.C4979a;

/* renamed from: com.shakebugs.shake.internal.l0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2761l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final a f40782e = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final String f40783a;

    /* renamed from: b, reason: collision with root package name */
    private final w4 f40784b;

    /* renamed from: c, reason: collision with root package name */
    private final C2741g0 f40785c;

    /* renamed from: d, reason: collision with root package name */
    private lj.o f40786d;

    /* renamed from: com.shakebugs.shake.internal.l0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C2761l0(String serverUrl, w4 newMessageListener, C2741g0 chatReconnectEventListener) {
        Intrinsics.d(serverUrl, "serverUrl");
        Intrinsics.d(newMessageListener, "newMessageListener");
        Intrinsics.d(chatReconnectEventListener, "chatReconnectEventListener");
        this.f40783a = serverUrl;
        this.f40784b = newMessageListener;
        this.f40785c = chatReconnectEventListener;
    }

    public final void a(String userId) {
        Intrinsics.d(userId, "userId");
        try {
            d4.a("Connecting chat web socket.");
            lj.o oVar = this.f40786d;
            if (oVar == null || !oVar.f51518b) {
                String a2 = AbstractC2792t0.a();
                C4166a c4166a = new C4166a();
                c4166a.n = "app_user_id=".concat(userId);
                c4166a.f53179k = kotlin.collections.z.m(new Pair("X-API-KEY", kotlin.collections.o.h(a2)));
                c4166a.f53141l = new String[]{"websocket"};
                lj.o a10 = AbstractC4167b.a(this.f40783a + "mobile", c4166a);
                this.f40786d = a10;
                a10.c("ticket_chat_added", this.f40784b);
                this.f40785c.a();
                lj.o oVar2 = this.f40786d;
                if (oVar2 != null) {
                    oVar2.c("connect", this.f40785c);
                }
                lj.o oVar3 = this.f40786d;
                if (oVar3 != null) {
                    C4979a.a(new lj.m(oVar3, 0));
                }
                d4.a("Chat web socket connected.");
            }
        } catch (Exception e10) {
            d4.a("Failed to connect chat websocket.", e10);
        }
    }

    public final void a() {
        try {
            lj.o oVar = this.f40786d;
            if (oVar == null || oVar.f51518b) {
                lj.o oVar2 = this.f40786d;
                if (oVar2 != null) {
                    C4979a.a(new lj.m(oVar2, 1));
                }
                this.f40786d = null;
                d4.a("Chat web socket disconnected.");
            }
        } catch (Exception e10) {
            d4.a("Failed to disconnect socket server.", e10);
        }
    }
}
