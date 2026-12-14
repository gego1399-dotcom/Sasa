package com.google.firebase.analytics.connector;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.E3;
import com.google.android.gms.internal.measurement.M3;
import com.google.firebase.DataCollectionDefaultChange;
import we.C5106a;
import we.InterfaceC5107b;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements InterfaceC5107b {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ a f33022a = new a();

    @Override // we.InterfaceC5107b
    public final void a(C5106a c5106a) {
        boolean z5 = ((DataCollectionDefaultChange) c5106a.a()).enabled;
        synchronized (AnalyticsConnectorImpl.class) {
            M3 m32 = ((AnalyticsConnectorImpl) Preconditions.checkNotNull(AnalyticsConnectorImpl.f33017c)).f33018a.f30802a;
            m32.c(new E3(m32, z5));
        }
    }
}
