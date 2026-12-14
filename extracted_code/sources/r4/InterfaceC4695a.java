package r4;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;

/* renamed from: r4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC4695a extends Closeable {
    Cursor D1(InterfaceC4699e interfaceC4699e);

    Cursor F1(String str);

    boolean G();

    void I();

    void K();

    void L(String str);

    boolean a2();

    boolean d0();

    f d1(String str);

    Cursor e1(InterfaceC4699e interfaceC4699e, CancellationSignal cancellationSignal);

    void f0();

    void h0();

    boolean isOpen();

    void m1();

    int m2(ContentValues contentValues, Object[] objArr);

    void r0();

    void x1(Object[] objArr);
}
