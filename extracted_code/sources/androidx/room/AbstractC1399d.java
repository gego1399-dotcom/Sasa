package androidx.room;

import Rd.A0;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.C4073c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;
import q4.InterfaceC4645c;
import xj.C5218b;

/* renamed from: androidx.room.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1399d {
    public abstract void bind(InterfaceC4645c interfaceC4645c, Object obj);

    public abstract String createQuery();

    public final void insert(InterfaceC4643a connection, Object obj) {
        Intrinsics.d(connection, "connection");
        if (obj == null) {
            return;
        }
        InterfaceC4645c p22 = connection.p2(createQuery());
        try {
            bind(p22, obj);
            p22.l2();
            A0.n(p22, null);
        } finally {
        }
    }

    public final long insertAndReturnId(InterfaceC4643a connection, Object obj) {
        Intrinsics.d(connection, "connection");
        if (obj == null) {
            return -1L;
        }
        InterfaceC4645c p22 = connection.p2(createQuery());
        try {
            bind(p22, obj);
            p22.l2();
            A0.n(p22, null);
            return A0.w(connection);
        } finally {
        }
    }

    public final long[] insertAndReturnIdsArray(InterfaceC4643a connection, Collection<Object> collection) {
        long j10;
        Intrinsics.d(connection, "connection");
        if (collection == null) {
            return new long[0];
        }
        InterfaceC4645c p22 = connection.p2(createQuery());
        try {
            int size = collection.size();
            long[] jArr = new long[size];
            for (int i10 = 0; i10 < size; i10++) {
                Object G5 = CollectionsKt.G(collection, i10);
                if (G5 != null) {
                    bind(p22, G5);
                    p22.l2();
                    p22.reset();
                    j10 = A0.w(connection);
                } else {
                    j10 = -1;
                }
                jArr[i10] = j10;
            }
            A0.n(p22, null);
            return jArr;
        } finally {
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(InterfaceC4643a connection, Collection<Object> collection) {
        long j10;
        Intrinsics.d(connection, "connection");
        if (collection == null) {
            return new Long[0];
        }
        InterfaceC4645c p22 = connection.p2(createQuery());
        try {
            int size = collection.size();
            Long[] lArr = new Long[size];
            for (int i10 = 0; i10 < size; i10++) {
                Object G5 = CollectionsKt.G(collection, i10);
                if (G5 != null) {
                    bind(p22, G5);
                    p22.l2();
                    p22.reset();
                    j10 = A0.w(connection);
                } else {
                    j10 = -1;
                }
                lArr[i10] = Long.valueOf(j10);
            }
            A0.n(p22, null);
            return lArr;
        } finally {
        }
    }

    public final List<Long> insertAndReturnIdsList(InterfaceC4643a connection, Object[] objArr) {
        Intrinsics.d(connection, "connection");
        if (objArr == null) {
            return CollectionsKt.emptyList();
        }
        C5218b g8 = kotlin.collections.o.g();
        InterfaceC4645c p22 = connection.p2(createQuery());
        try {
            for (Object obj : objArr) {
                if (obj != null) {
                    bind(p22, obj);
                    p22.l2();
                    p22.reset();
                    g8.add(Long.valueOf(A0.w(connection)));
                } else {
                    g8.add(-1L);
                }
            }
            Unit unit = Unit.INSTANCE;
            A0.n(p22, null);
            return kotlin.collections.o.a(g8);
        } finally {
        }
    }

    public final void insert(InterfaceC4643a connection, Object[] objArr) {
        Intrinsics.d(connection, "connection");
        if (objArr == null) {
            return;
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
                }
            }
            Unit unit = Unit.INSTANCE;
            A0.n(p22, null);
        } finally {
        }
    }

    public final long[] insertAndReturnIdsArray(InterfaceC4643a connection, Object[] objArr) {
        long j10;
        Intrinsics.d(connection, "connection");
        if (objArr == null) {
            return new long[0];
        }
        InterfaceC4645c p22 = connection.p2(createQuery());
        try {
            int length = objArr.length;
            long[] jArr = new long[length];
            for (int i10 = 0; i10 < length; i10++) {
                Object obj = objArr[i10];
                if (obj != null) {
                    bind(p22, obj);
                    p22.l2();
                    p22.reset();
                    j10 = A0.w(connection);
                } else {
                    j10 = -1;
                }
                jArr[i10] = j10;
            }
            A0.n(p22, null);
            return jArr;
        } finally {
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(InterfaceC4643a connection, Object[] objArr) {
        long j10;
        Intrinsics.d(connection, "connection");
        if (objArr == null) {
            return new Long[0];
        }
        InterfaceC4645c p22 = connection.p2(createQuery());
        try {
            int length = objArr.length;
            Long[] lArr = new Long[length];
            for (int i10 = 0; i10 < length; i10++) {
                Object obj = objArr[i10];
                if (obj != null) {
                    bind(p22, obj);
                    p22.l2();
                    p22.reset();
                    j10 = A0.w(connection);
                } else {
                    j10 = -1;
                }
                lArr[i10] = Long.valueOf(j10);
            }
            A0.n(p22, null);
            return lArr;
        } finally {
        }
    }

    public final void insert(InterfaceC4643a connection, Iterable<Object> iterable) {
        Intrinsics.d(connection, "connection");
        if (iterable == null) {
            return;
        }
        InterfaceC4645c p22 = connection.p2(createQuery());
        try {
            for (Object obj : iterable) {
                if (obj != null) {
                    bind(p22, obj);
                    p22.l2();
                    p22.reset();
                }
            }
            Unit unit = Unit.INSTANCE;
            A0.n(p22, null);
        } finally {
        }
    }

    public final List<Long> insertAndReturnIdsList(InterfaceC4643a connection, Collection<Object> collection) {
        Intrinsics.d(connection, "connection");
        if (collection == null) {
            return CollectionsKt.emptyList();
        }
        C5218b g8 = kotlin.collections.o.g();
        InterfaceC4645c p22 = connection.p2(createQuery());
        try {
            for (Object obj : collection) {
                if (obj != null) {
                    bind(p22, obj);
                    p22.l2();
                    p22.reset();
                    g8.add(Long.valueOf(A0.w(connection)));
                } else {
                    g8.add(-1L);
                }
            }
            Unit unit = Unit.INSTANCE;
            A0.n(p22, null);
            return kotlin.collections.o.a(g8);
        } finally {
        }
    }
}
