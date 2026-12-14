package x5;

import android.location.GnssStatus;

/* loaded from: classes3.dex */
public final class l extends GnssStatus.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f57447a;

    public l(m mVar) {
        this.f57447a = mVar;
    }

    @Override // android.location.GnssStatus.Callback
    public final void onSatelliteStatusChanged(GnssStatus gnssStatus) {
        double satelliteCount = gnssStatus.getSatelliteCount();
        m mVar = this.f57447a;
        mVar.f57454g = satelliteCount;
        mVar.f57455h = 0.0d;
        for (int i10 = 0; i10 < mVar.f57454g; i10++) {
            if (gnssStatus.usedInFix(i10)) {
                mVar.f57455h += 1.0d;
            }
        }
    }
}
