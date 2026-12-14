package androidx.room;

import Rd.A0;
import kotlin.Unit;
import kotlin.collections.C4073c;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;
import q4.InterfaceC4645c;

/* renamed from: androidx.room.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1398c {
    public abstract void bind(InterfaceC4645c interfaceC4645c, Object obj);

    public abstract String createQuery();

    public final int handle(InterfaceC4643a connection, Object obj) {
        Intrinsics.d(connection, "connection");
        if (obj == null) {
            return 0;
        }
        InterfaceC4645c p22 = connection.p2(createQuery());
        try {
            bind(p22, obj);
            p22.l2();
            A0.n(p22, null);
            return A0.y(connection);
        } finally {
        }
    }

    public final int handleMultiple(InterfaceC4643a connection, Iterable<Object> iterable) {
        Intrinsics.d(connection, "connection");
        int i10 = 0;
        if (iterable == null) {
            return 0;
        }
        InterfaceC4645c p22 = connection.p2(createQuery());
        try {
            for (Object obj : iterable) {
                if (obj != null) {
                    bind(p22, obj);
                    p22.l2();
                    p22.reset();
                    i10 += A0.y(connection);
                }
            }
            Unit unit = Unit.INSTANCE;
            A0.n(p22, null);
            return i10;
        } finally {
        }
    }

    public final int handleMultiple(InterfaceC4643a connection, Object[] objArr) {
        Intrinsics.d(connection, "connection");
        int i10 = 0;
        if (objArr == null) {
            return 0;
        }
        InterfaceC4645c p22 = connection.p2(createQuery());
        try {
            C4073c g8 = kotlin.jvm.internal.A.g(objArr);
            while (g8.hasNext()) {
                Object next = g8.next();
                if (next != null) {
                    bind(p22, next);
                    p22.l2();
                    p22.reset();
                    i10 += A0.y(connection);
                }
            }
            Unit unit = Unit.INSTANCE;
            A0.n(p22, null);
            return i10;
        } finally {
        }
    }
}
