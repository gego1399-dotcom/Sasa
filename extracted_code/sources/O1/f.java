package O1;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class f implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11022a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11023b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f11024c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11025d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11026e;

    public /* synthetic */ f(Context context, int i10, String str, int i11, Object obj) {
        this.f11022a = i11;
        this.f11023b = str;
        this.f11024c = context;
        this.f11026e = obj;
        this.f11025d = i10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f11022a) {
            case 0:
                Object[] objArr = {(e) this.f11026e};
                ArrayList arrayList = new ArrayList(1);
                Object obj = objArr[0];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
                return i.b(this.f11023b, this.f11024c, Collections.unmodifiableList(arrayList), this.f11025d);
            default:
                try {
                    return i.b(this.f11023b, this.f11024c, (List) this.f11026e, this.f11025d);
                } catch (Throwable unused) {
                    return new h(-3);
                }
        }
    }
}
