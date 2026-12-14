package E6;

import C2.P;
import K2.N;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.checkout.components.interfaces.api.TokenizableComponent;
import com.checkout.components.interfaces.component.StoredCardSubmitHandler;
import com.huawei.hms.adapter.internal.AvailableCode;
import hd.J;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import vi.C5066c;

/* loaded from: classes.dex */
public class v implements Z6.a, F3.h, F6.a, G6.a, StoredCardSubmitHandler, H3.k, I6.r, N, g3.r, L6.n, L6.D {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4119a;

    public /* synthetic */ v(int i10) {
        this.f4119a = i10;
    }

    public static final int q(int[] iArr) {
        if (iArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int i10 = iArr[0];
        int i11 = 1;
        int length = iArr.length - 1;
        if (1 <= length) {
            while (true) {
                i10 *= iArr[i11];
                if (i11 == length) {
                    break;
                }
                i11++;
            }
        }
        return i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void r(android.content.Context r25) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E6.v.r(android.content.Context):void");
    }

    public static void s(Object... args) {
        Intrinsics.d(args, "args");
        for (v vVar : Im.a.f8130b) {
            Object[] copyOf = Arrays.copyOf(args, args.length);
            vVar.getClass();
            s(copyOf);
        }
    }

    public static void t(Object... args) {
        Intrinsics.d(args, "args");
        for (v vVar : Im.a.f8130b) {
            Object[] copyOf = Arrays.copyOf(args, args.length);
            vVar.getClass();
            t(copyOf);
        }
    }

    public static byte[] u(long j10, J j11) {
        H3.a aVar = new H3.a(1);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(j11.size());
        Iterator<E> it = j11.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) aVar.apply(it.next()));
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j10);
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(bundle);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    @Override // I6.r
    public I6.q R0(I6.w wVar) {
        return new I6.y(wVar.a(I6.g.class, InputStream.class), 1);
    }

    @Override // G6.a
    public File a(C6.f fVar) {
        return null;
    }

    @Override // F6.a
    public void b(int i10) {
    }

    @Override // F6.a
    public Bitmap c(int i10, int i11, Bitmap.Config config) {
        return Bitmap.createBitmap(i10, i11, config);
    }

    @Override // Z6.a
    public Object create() {
        switch (this.f4119a) {
            case 1:
                return new D();
            default:
                try {
                    return new G6.h(MessageDigest.getInstance("SHA-256"));
                } catch (NoSuchAlgorithmException e10) {
                    throw new RuntimeException(e10);
                }
        }
    }

    @Override // F6.a
    public void d(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // H3.k
    public int e(androidx.media3.common.b bVar) {
        return 1;
    }

    @Override // F3.h
    public long f(k3.o oVar) {
        return -1L;
    }

    @Override // G6.a
    public void g(C6.f fVar, C5066c c5066c) {
    }

    @Override // H3.k
    public H3.m h(androidx.media3.common.b bVar) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // F6.a
    public void i() {
    }

    @Override // L6.n
    public void i0(F6.a aVar, Bitmap bitmap) {
    }

    @Override // H3.k
    public boolean j(androidx.media3.common.b bVar) {
        return false;
    }

    @Override // g3.r
    public Object k(Uri uri, F2.j jVar) {
        return Long.valueOf(P.T(new BufferedReader(new InputStreamReader(jVar)).readLine()));
    }

    @Override // L6.D
    public void l(MediaExtractor mediaExtractor, Object obj) {
        switch (this.f4119a) {
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
                mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
                break;
            default:
                mediaExtractor.setDataSource(new L6.C(0, (ByteBuffer) obj));
                break;
        }
    }

    @Override // F3.h
    public k3.y m() {
        return new k3.r(-9223372036854775807L);
    }

    @Override // L6.n
    public void m0() {
    }

    @Override // F6.a
    public Bitmap n(int i10, int i11, Bitmap.Config config) {
        return Bitmap.createBitmap(i10, i11, config);
    }

    @Override // L6.D
    public void o(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        switch (this.f4119a) {
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
                mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
                break;
            default:
                mediaMetadataRetriever.setDataSource(new L6.C(0, (ByteBuffer) obj));
                break;
        }
    }

    @Override // F3.h
    public void p(long j10) {
    }

    @Override // com.checkout.components.interfaces.component.StoredCardSubmitHandler
    public Object showNewCardFormErrors(Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.checkout.components.interfaces.component.StoredCardSubmitHandler
    public Object submitNewCard(String str, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.checkout.components.interfaces.component.StoredCardSubmitHandler
    public Object submitPayment(String str, String str2, TokenizableComponent tokenizableComponent, String str3, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.checkout.components.interfaces.component.StoredCardSubmitHandler
    public Object tokenizeNewCard(Continuation continuation) {
        return Unit.INSTANCE;
    }

    public bl.d v() {
        switch (this.f4119a) {
            case 12:
                Instant now = Instant.now();
                Intrinsics.c(now, "now(...)");
                bl.d dVar = bl.d.f23228c;
                return bl.f.b(now.getNano(), now.getEpochSecond());
            default:
                bl.d dVar2 = bl.d.f23228c;
                long currentTimeMillis = System.currentTimeMillis();
                long j10 = currentTimeMillis / 1000;
                if ((currentTimeMillis ^ 1000) < 0 && j10 * 1000 != currentTimeMillis) {
                    j10--;
                }
                long j11 = currentTimeMillis % 1000;
                return j10 < -31557014167219200L ? bl.d.f23228c : j10 > 31556889864403199L ? bl.d.f23229d : bl.f.b((int) ((j11 + (1000 & (((j11 ^ 1000) & ((-j11) | j11)) >> 63))) * 1000000), j10);
        }
    }

    public v() {
        this.f4119a = 21;
        new ThreadLocal();
    }
}
