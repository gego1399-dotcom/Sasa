package Hh;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import io.flutter.embedding.engine.FlutterJNI;

/* loaded from: classes.dex */
public final class t extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6607a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6608b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(Object obj, Handler handler, int i10) {
        super(handler);
        this.f6607a = i10;
        this.f6608b = obj;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.f6607a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z5) {
        switch (this.f6607a) {
            case 0:
                super.onChange(z5);
                w wVar = (w) this.f6608b;
                if (wVar.f6625j != null) {
                    wVar.f();
                    break;
                }
                break;
            default:
                onChange(z5, null);
                break;
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z5, Uri uri) {
        switch (this.f6607a) {
            case 1:
                io.flutter.view.f fVar = (io.flutter.view.f) this.f6608b;
                if (!fVar.u) {
                    if (Settings.Global.getFloat(fVar.f47588f, "transition_animation_scale", 1.0f) == BitmapDescriptorFactory.HUE_RED) {
                        fVar.f47594l |= 4;
                    } else {
                        fVar.f47594l &= -5;
                    }
                    ((FlutterJNI) fVar.f47584b.f1974c).setAccessibilityFeatures(fVar.f47594l);
                    break;
                }
                break;
            default:
                super.onChange(z5, uri);
                break;
        }
    }
}
