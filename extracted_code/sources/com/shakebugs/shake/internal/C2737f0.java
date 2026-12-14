package com.shakebugs.shake.internal;

import android.content.Intent;
import com.shakebugs.shake.chat.ChatNotification;
import com.shakebugs.shake.internal.domain.models.User;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.f0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2737f0 extends AbstractC2797u1 {

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC2803w1 f40482b;

    /* renamed from: c, reason: collision with root package name */
    private final ia f40483c;

    /* renamed from: d, reason: collision with root package name */
    private final g8 f40484d;

    /* renamed from: com.shakebugs.shake.internal.f0$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final Intent f40485a;

        public a(Intent intent) {
            this.f40485a = intent;
        }

        public final Intent a() {
            return this.f40485a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f40485a, ((a) obj).f40485a);
        }

        public int hashCode() {
            Intent intent = this.f40485a;
            if (intent == null) {
                return 0;
            }
            return intent.hashCode();
        }

        public String toString() {
            return "Params(data=" + this.f40485a + ')';
        }
    }

    public C2737f0(InterfaceC2803w1 featureFlagProvider, ia userRepository, g8 shakeReportOpener) {
        Intrinsics.d(featureFlagProvider, "featureFlagProvider");
        Intrinsics.d(userRepository, "userRepository");
        Intrinsics.d(shakeReportOpener, "shakeReportOpener");
        this.f40482b = featureFlagProvider;
        this.f40483c = userRepository;
        this.f40484d = shakeReportOpener;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2797u1
    public /* bridge */ /* synthetic */ Object a(Object obj) {
        a((a) obj);
        return Unit.INSTANCE;
    }

    public void a(a aVar) {
        d4.a("Handling chat notification tap.");
        Intent a2 = aVar != null ? aVar.a() : null;
        String stringExtra = a2 != null ? a2.getStringExtra(ChatNotification.ID) : null;
        if (stringExtra == null) {
            d4.a("Ticket ID not provided. Skipping notification tap.");
            return;
        }
        String stringExtra2 = a2.getStringExtra(ChatNotification.USER);
        if (stringExtra2 == null) {
            d4.a("User ID not provided. Skipping notification tap.");
            return;
        }
        User b7 = this.f40483c.b();
        String userId = b7 != null ? b7.getUserId() : null;
        if (userId == null || userId.length() == 0) {
            d4.a("User not registered. Skipping notification tap.");
            return;
        }
        if (!Intrinsics.areEqual(b7 != null ? b7.getUserId() : null, stringExtra2)) {
            d4.a("User is not recipient. Skipping chat notification.");
            return;
        }
        if (!this.f40482b.e()) {
            d4.a("User feedback disabled. Skipping notification tap.");
            return;
        }
        if (Intrinsics.areEqual(AbstractC2792t0.d(), stringExtra)) {
            d4.a("Chat screen is opened. Skipping notification tap.");
        } else if (this.f40482b.f() || this.f40482b.l()) {
            d4.a("Report in progress. Skipping notification tap.");
        } else {
            this.f40484d.a(stringExtra);
        }
    }
}
