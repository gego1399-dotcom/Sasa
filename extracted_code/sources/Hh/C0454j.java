package Hh;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* renamed from: Hh.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0454j {

    /* renamed from: a, reason: collision with root package name */
    public String f6563a;

    /* renamed from: b, reason: collision with root package name */
    public List f6564b;

    /* renamed from: c, reason: collision with root package name */
    public String f6565c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6566d;

    /* renamed from: e, reason: collision with root package name */
    public String f6567e;

    /* renamed from: f, reason: collision with root package name */
    public Fe.c f6568f;

    /* renamed from: g, reason: collision with root package name */
    public int f6569g;

    /* renamed from: h, reason: collision with root package name */
    public int f6570h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f6571i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f6572j;

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("initial_route", this.f6565c);
        bundle.putBoolean("handle_deeplinking", this.f6566d);
        bundle.putString("app_bundle_path", this.f6567e);
        bundle.putString("dart_entrypoint", "main");
        bundle.putString("dart_entrypoint_uri", this.f6563a);
        bundle.putStringArrayList("dart_entrypoint_args", this.f6564b != null ? new ArrayList<>(this.f6564b) : null);
        Fe.c cVar = this.f6568f;
        if (cVar != null) {
            HashSet hashSet = cVar.f5153a;
            bundle.putStringArray("initialization_args", (String[]) hashSet.toArray(new String[hashSet.size()]));
        }
        int i10 = this.f6569g;
        bundle.putString("flutterview_render_mode", i10 != 0 ? A.B.C(i10) : "surface");
        int i11 = this.f6570h;
        bundle.putString("flutterview_transparency_mode", i11 != 0 ? A.B.D(i11) : "transparent");
        bundle.putBoolean("should_attach_engine_to_activity", true);
        bundle.putBoolean("destroy_engine_with_fragment", true);
        bundle.putBoolean("should_automatically_handle_on_back_pressed", this.f6571i);
        bundle.putBoolean("should_delay_first_android_view_draw", this.f6572j);
        return bundle;
    }
}
