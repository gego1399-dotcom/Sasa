package p;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;

/* renamed from: p.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4546d extends ContextWrapper {

    /* renamed from: f, reason: collision with root package name */
    public static Configuration f53720f;

    /* renamed from: a, reason: collision with root package name */
    public int f53721a;

    /* renamed from: b, reason: collision with root package name */
    public Resources.Theme f53722b;

    /* renamed from: c, reason: collision with root package name */
    public LayoutInflater f53723c;

    /* renamed from: d, reason: collision with root package name */
    public Configuration f53724d;

    /* renamed from: e, reason: collision with root package name */
    public Resources f53725e;

    public C4546d(Context context, int i10) {
        super(context);
        this.f53721a = i10;
    }

    public final void a(Configuration configuration) {
        if (this.f53725e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f53724d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f53724d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        if (this.f53722b == null) {
            this.f53722b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f53722b.setTo(theme);
            }
        }
        this.f53722b.applyStyle(this.f53721a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f53725e == null) {
            Configuration configuration = this.f53724d;
            if (configuration != null) {
                if (f53720f == null) {
                    Configuration configuration2 = new Configuration();
                    configuration2.fontScale = BitmapDescriptorFactory.HUE_RED;
                    f53720f = configuration2;
                }
                if (!configuration.equals(f53720f)) {
                    this.f53725e = createConfigurationContext(this.f53724d).getResources();
                }
            }
            this.f53725e = super.getResources();
        }
        return this.f53725e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f53723c == null) {
            this.f53723c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f53723c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f53722b;
        if (theme != null) {
            return theme;
        }
        if (this.f53721a == 0) {
            this.f53721a = R.style.Theme_AppCompat_Light;
        }
        b();
        return this.f53722b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i10) {
        if (this.f53721a != i10) {
            this.f53721a = i10;
            b();
        }
    }
}
