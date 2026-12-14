package com.shakebugs.shake.internal;

import android.view.View;
import com.shakebugs.shake.internal.domain.models.NetworkRequest;
import com.shakebugs.shake.internal.domain.models.NotificationEvent;
import com.shakebugs.shake.privacy.NetworkRequestEditor;
import com.shakebugs.shake.privacy.NetworkRequestsFilter;
import com.shakebugs.shake.privacy.NotificationEventEditor;
import com.shakebugs.shake.privacy.NotificationEventsFilter;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes4.dex */
public final class b6 {

    /* renamed from: d, reason: collision with root package name */
    public static final a f40336d = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final C2783q2 f40337a = new C2783q2();

    /* renamed from: b, reason: collision with root package name */
    private final va f40338b = new va();

    /* renamed from: c, reason: collision with root package name */
    private final va f40339c = new va();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final C2783q2 a() {
        return this.f40337a;
    }

    public final va b() {
        return this.f40339c;
    }

    public final va c() {
        return this.f40338b;
    }

    public final NetworkRequest a(NetworkRequest networkRequest) {
        NetworkRequestsFilter a2 = this.f40337a.a();
        if (a2 == null) {
            return networkRequest;
        }
        NetworkRequestEditor filter = a2.filter(new NetworkRequestEditor(networkRequest));
        if (filter != null) {
            return filter.build();
        }
        return null;
    }

    public final NotificationEvent a(NotificationEvent notificationEvent) {
        NotificationEventsFilter b7 = this.f40337a.b();
        if (b7 == null) {
            return notificationEvent;
        }
        NotificationEventEditor filter = b7.filter(new NotificationEventEditor(notificationEvent));
        if (filter != null) {
            return filter.build();
        }
        return null;
    }

    public final boolean a(View view) {
        if (CollectionsKt.D(this.f40338b.b(), view)) {
            return true;
        }
        Iterator it = this.f40339c.b().iterator();
        if (it.hasNext()) {
            return ua.a((View) it.next(), view);
        }
        return false;
    }
}
