package com.deliveryhero.adtechsdk.data.model;

import Kf.b;
import Kf.g;
import Kf.l;
import Of.c;
import Of.f;
import Vf.a;
import android.os.Handler;
import android.view.View;
import com.deliveryhero.adtechsdk.domain.model.Creative;
import com.deliveryhero.adtechsdk.domain.model.FriendlyObstructionType;
import com.deliveryhero.adtechsdk.domain.model.OpenMeasurementAdTracker;
import com.deliveryhero.adtechsdk.domain.model.OpenMeasurementMediaTracker;
import com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u000eJ)\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u0012J\u000f\u0010\u001c\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u000eJ\u000f\u0010\u001d\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/model/OpenMeasurementSessionImpl;", "Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementSession;", "Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "creative", "LKf/b;", "adSession", "Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementAdTracker;", "adEvents", "Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementMediaTracker;", "mediaEvents", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/model/Creative;LKf/b;Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementAdTracker;Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementMediaTracker;)V", "", "start", "()V", "Landroid/view/View;", "view", "startTrackingViewability", "(Landroid/view/View;)V", "stopTrackingViewability", "friendlyObstruction", "Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstructionType;", "type", "", Param.REASON, "addFriendlyObstruction", "(Landroid/view/View;Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstructionType;Ljava/lang/String;)V", "removeFriendlyObstruction", "removeAllFriendlyObstructions", "finish", "Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "getCreative", "()Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "LKf/b;", "Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementAdTracker;", "getAdEvents", "()Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementAdTracker;", "Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementMediaTracker;", "getMediaEvents", "()Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementMediaTracker;", "_adView", "Landroid/view/View;", "getAdView", "()Landroid/view/View;", "adView", "", "isTrackingViewability", "()Z", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class OpenMeasurementSessionImpl implements OpenMeasurementSession {
    private View _adView;
    private final OpenMeasurementAdTracker adEvents;
    private final b adSession;
    private final Creative creative;
    private final OpenMeasurementMediaTracker mediaEvents;

    public OpenMeasurementSessionImpl(Creative creative, b adSession, OpenMeasurementAdTracker adEvents, OpenMeasurementMediaTracker mediaEvents) {
        Intrinsics.d(creative, "creative");
        Intrinsics.d(adSession, "adSession");
        Intrinsics.d(adEvents, "adEvents");
        Intrinsics.d(mediaEvents, "mediaEvents");
        this.creative = creative;
        this.adSession = adSession;
        this.adEvents = adEvents;
        this.mediaEvents = mediaEvents;
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession
    public void addFriendlyObstruction(View friendlyObstruction, FriendlyObstructionType type, String reason) {
        g oMIDPurpose;
        f fVar;
        Intrinsics.d(friendlyObstruction, "friendlyObstruction");
        Intrinsics.d(type, "type");
        b bVar = this.adSession;
        oMIDPurpose = OpenMeasurementSessionImplKt.toOMIDPurpose(type);
        l lVar = (l) bVar;
        if (lVar.f9226g) {
            return;
        }
        Of.g gVar = lVar.f9222c;
        gVar.getClass();
        ArrayList arrayList = gVar.f11416a;
        Pattern pattern = Of.g.f11415b;
        if (reason != null) {
            if (reason.length() > 50) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
            }
            if (!Of.g.f11415b.matcher(reason).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                fVar = null;
                break;
            } else {
                fVar = (f) it.next();
                if (fVar.f11411a.get() == friendlyObstruction) {
                    break;
                }
            }
        }
        if (fVar == null) {
            arrayList.add(new f(friendlyObstruction, oMIDPurpose, reason));
        }
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession
    public void finish() {
        stopTrackingViewability();
        l lVar = (l) this.adSession;
        if (lVar.f9226g) {
            return;
        }
        lVar.f9223d.clear();
        if (!lVar.f9226g) {
            lVar.f9222c.f11416a.clear();
        }
        lVar.f9226g = true;
        a aVar = lVar.f9224e;
        Ol.l.h(aVar.f17040d, "finishSession", aVar.f17037a);
        c cVar = c.f11405c;
        boolean z5 = cVar.f11407b.size() > 0;
        cVar.f11406a.remove(lVar);
        cVar.f11407b.remove(lVar);
        if (z5 && cVar.f11407b.size() <= 0) {
            G6.g b7 = G6.g.b();
            b7.getClass();
            Xf.a aVar2 = Xf.a.f18328g;
            aVar2.getClass();
            Handler handler = Xf.a.f18330i;
            if (handler != null) {
                handler.removeCallbacks(Xf.a.f18332k);
                Xf.a.f18330i = null;
            }
            aVar2.f18333a.clear();
            Xf.a.f18329h.post(new Dc.f(9, aVar2));
            Of.b bVar = Of.b.f11404d;
            bVar.f11408a = false;
            bVar.f11410c = null;
            Nf.b bVar2 = (Nf.b) b7.f5571c;
            bVar2.f10830b.getContentResolver().unregisterContentObserver(bVar2);
        }
        lVar.f9224e.f();
        lVar.f9224e = null;
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession
    public OpenMeasurementAdTracker getAdEvents() {
        return this.adEvents;
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession
    /* renamed from: getAdView, reason: from getter */
    public View get_adView() {
        return this._adView;
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession
    public Creative getCreative() {
        return this.creative;
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession
    public OpenMeasurementMediaTracker getMediaEvents() {
        return this.mediaEvents;
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession
    public boolean isTrackingViewability() {
        return this._adView != null;
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession
    public void removeAllFriendlyObstructions() {
        l lVar = (l) this.adSession;
        if (lVar.f9226g) {
            return;
        }
        lVar.f9222c.f11416a.clear();
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession
    public void removeFriendlyObstruction(View friendlyObstruction) {
        f fVar;
        Intrinsics.d(friendlyObstruction, "friendlyObstruction");
        l lVar = (l) this.adSession;
        if (lVar.f9226g) {
            return;
        }
        Of.g gVar = lVar.f9222c;
        gVar.getClass();
        ArrayList arrayList = gVar.f11416a;
        Pattern pattern = Of.g.f11415b;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                fVar = null;
                break;
            } else {
                fVar = (f) it.next();
                if (fVar.f11411a.get() == friendlyObstruction) {
                    break;
                }
            }
        }
        if (fVar != null) {
            arrayList.remove(fVar);
        }
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession
    public void start() {
        this.adSession.c();
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession
    public void startTrackingViewability(View view) {
        Intrinsics.d(view, "view");
        this.adSession.b(view);
        this._adView = view;
    }

    @Override // com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession
    public void stopTrackingViewability() {
        this.adSession.b(null);
        this._adView = null;
    }
}
