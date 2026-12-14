package Lh;

import D.q0;
import Ih.h;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public final class c extends q0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f9846b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(h hVar, int i10) {
        super(hVar);
        this.f9846b = i10;
    }

    @Override // D.q0, Lh.a
    public final Bitmap b(ByteBuffer byteBuffer, d dVar) {
        switch (this.f9846b) {
            case 0:
                Bitmap b7 = super.b(byteBuffer, dVar);
                if (b7 != null) {
                    return b7;
                }
                int remaining = byteBuffer.remaining();
                byte[] bArr = new byte[remaining];
                byteBuffer.get(bArr);
                byteBuffer.rewind();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, remaining, options);
                if (dVar.f9850d == 0) {
                    return K0.c.n(decodeByteArray, dVar.f9851e);
                }
                Matrix matrix = new Matrix();
                matrix.postRotate(dVar.f9850d);
                Bitmap createBitmap = Bitmap.createBitmap(decodeByteArray, 0, 0, decodeByteArray.getWidth(), decodeByteArray.getHeight(), matrix, true);
                decodeByteArray.recycle();
                return K0.c.n(createBitmap, dVar.f9851e);
            default:
                return K0.c.n(super.b(byteBuffer, dVar), dVar.f9851e);
        }
    }
}
