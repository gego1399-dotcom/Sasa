package Oc;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import e.C3080a;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final TimeInterpolator f11265a;

    /* renamed from: b, reason: collision with root package name */
    public final View f11266b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11267c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11268d;

    /* renamed from: e, reason: collision with root package name */
    public final int f11269e;

    /* renamed from: f, reason: collision with root package name */
    public C3080a f11270f;

    public a(View view) {
        this.f11266b = view;
        Context context = view.getContext();
        this.f11265a = Ol.d.M(context, R.attr.motionEasingStandardDecelerateInterpolator, new PathInterpolator(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 1.0f));
        this.f11267c = Ol.d.L(context, R.attr.motionDurationMedium2, 300);
        this.f11268d = Ol.d.L(context, R.attr.motionDurationShort3, 150);
        this.f11269e = Ol.d.L(context, R.attr.motionDurationShort2, 100);
    }
}
