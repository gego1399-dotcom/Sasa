package com.google.firebase.analytics.connector.internal;

import Id.a;
import Id.b;
import Id.c;
import Id.j;
import android.content.Context;
import androidx.room.I;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.analytics.connector.AnalyticsConnectorImpl;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import we.d;

/* loaded from: classes.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AnalyticsConnector lambda$getComponents$0(c cVar) {
        return AnalyticsConnectorImpl.getInstance((FirebaseApp) cVar.a(FirebaseApp.class), (Context) cVar.a(Context.class), (d) cVar.a(d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<b> getComponents() {
        a b7 = b.b(AnalyticsConnector.class);
        b7.a(j.b(FirebaseApp.class));
        b7.a(j.b(Context.class));
        b7.a(j.b(d.class));
        b7.f7875g = io.sentry.hints.j.f49124b;
        b7.c(2);
        return Arrays.asList(b7.b(), I.Z("fire-analytics", "23.2.0"));
    }
}
