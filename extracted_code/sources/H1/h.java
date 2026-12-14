package H1;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final ColorStateList f6070a;

    /* renamed from: b, reason: collision with root package name */
    public final Configuration f6071b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6072c;

    public h(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f6070a = colorStateList;
        this.f6071b = configuration;
        this.f6072c = theme == null ? 0 : theme.hashCode();
    }
}
