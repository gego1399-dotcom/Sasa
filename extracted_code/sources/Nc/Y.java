package nc;

import android.content.SharedPreferences;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
public final class Y {

    /* renamed from: a, reason: collision with root package name */
    public final String f52521a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f52522b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f52523c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f52524d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Z f52525e;

    public Y(Z z5, String str, boolean z6) {
        this.f52525e = z5;
        Preconditions.checkNotEmpty(str);
        this.f52521a = str;
        this.f52522b = z6;
    }

    public final boolean a() {
        if (!this.f52523c) {
            this.f52523c = true;
            this.f52524d = this.f52525e.F().getBoolean(this.f52521a, this.f52522b);
        }
        return this.f52524d;
    }

    public final void b(boolean z5) {
        SharedPreferences.Editor edit = this.f52525e.F().edit();
        edit.putBoolean(this.f52521a, z5);
        edit.apply();
        this.f52524d = z5;
    }
}
