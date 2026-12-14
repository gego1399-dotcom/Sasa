package ci;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.maps.model.Tile;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes4.dex */
public final class V0 implements lc.k {

    /* renamed from: b, reason: collision with root package name */
    public final String f23873b;

    /* renamed from: c, reason: collision with root package name */
    public final C1658z f23874c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f23875d = new Handler(Looper.getMainLooper());

    public V0(C1658z c1658z, String str) {
        this.f23873b = str;
        this.f23874c = c1658z;
    }

    @Override // lc.k
    public final Tile getTile(int i10, int i11, int i12) {
        Tile tile = lc.k.f51376a;
        U0 u02 = new U0(this, i10, i11, i12);
        int i13 = u02.f23868d;
        int i14 = u02.f23866b;
        int i15 = u02.f23867c;
        this.f23875d.post(new T2.p(18, u02, new D0(i14, i15)));
        try {
            ((CountDownLatch) u02.f23869e).await();
            try {
                H0 h02 = (H0) u02.f23870f;
                if (h02 != null) {
                    return new Tile((int) h02.f23792a, (int) h02.f23793b, h02.f23794c);
                }
                Log.e("TileProviderController", String.format("Did not receive tile data for tile: x = %d, y= %d, zoom = %d", Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i13)));
                return tile;
            } catch (Exception e10) {
                Log.e("TileProviderController", "Can't parse tile data", e10);
                return tile;
            }
        } catch (InterruptedException e11) {
            Log.e("TileProviderController", String.format("countDownLatch: can't get tile: x = %d, y= %d, zoom = %d", Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i13)), e11);
        }
    }
}
