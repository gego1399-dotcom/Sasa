package nc;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdb;

/* renamed from: nc.z0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4428z0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f53001a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f53002b;

    /* renamed from: c, reason: collision with root package name */
    public final long f53003c;

    /* renamed from: d, reason: collision with root package name */
    public final zzdb f53004d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f53005e;

    /* renamed from: f, reason: collision with root package name */
    public final Long f53006f;

    /* renamed from: g, reason: collision with root package name */
    public final Long f53007g;

    /* renamed from: h, reason: collision with root package name */
    public final String f53008h;

    public C4428z0(Context context, zzdb zzdbVar, Long l10, Long l11) {
        this.f53005e = true;
        Preconditions.checkNotNull(context);
        Context applicationContext = context.getApplicationContext();
        Preconditions.checkNotNull(applicationContext);
        this.f53001a = applicationContext;
        this.f53006f = l10;
        this.f53007g = l11;
        if (zzdbVar != null) {
            this.f53004d = zzdbVar;
            this.f53005e = zzdbVar.f30537c;
            this.f53003c = zzdbVar.f30536b;
            this.f53008h = zzdbVar.f30539e;
            Bundle bundle = zzdbVar.f30538d;
            if (bundle != null) {
                this.f53002b = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
