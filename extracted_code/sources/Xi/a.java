package Xi;

import Ac.h;
import com.google.android.gms.internal.auth.AbstractC2083t;
import ej.m;
import fj.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18386a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f18387b;

    /* renamed from: c, reason: collision with root package name */
    public Object f18388c;

    public /* synthetic */ a(int i10) {
        this.f18386a = i10;
    }

    @Override // Xi.b
    public final boolean a() {
        switch (this.f18386a) {
        }
        return this.f18387b;
    }

    public final boolean c(b bVar) {
        switch (this.f18386a) {
            case 0:
                if (!this.f18387b) {
                    synchronized (this) {
                        try {
                            if (!this.f18387b) {
                                h hVar = (h) this.f18388c;
                                if (hVar == null) {
                                    hVar = new h(4);
                                    int numberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(15));
                                    hVar.f746b = numberOfLeadingZeros - 1;
                                    hVar.f748d = (int) (0.75f * numberOfLeadingZeros);
                                    hVar.f749e = new Object[numberOfLeadingZeros];
                                    this.f18388c = hVar;
                                }
                                hVar.b(bVar);
                                return true;
                            }
                        } finally {
                        }
                    }
                }
                bVar.dispose();
                return false;
            default:
                if (!this.f18387b) {
                    synchronized (this) {
                        try {
                            if (!this.f18387b) {
                                LinkedList linkedList = (LinkedList) this.f18388c;
                                if (linkedList == null) {
                                    linkedList = new LinkedList();
                                    this.f18388c = linkedList;
                                }
                                linkedList.add(bVar);
                                return true;
                            }
                        } finally {
                        }
                    }
                }
                bVar.dispose();
                return false;
        }
    }

    public final boolean d(b bVar) {
        Object obj;
        switch (this.f18386a) {
            case 0:
                if (this.f18387b) {
                    return false;
                }
                synchronized (this) {
                    try {
                        if (this.f18387b) {
                            return false;
                        }
                        h hVar = (h) this.f18388c;
                        if (hVar != null) {
                            Object[] objArr = (Object[]) hVar.f749e;
                            int i10 = hVar.f746b;
                            int hashCode = bVar.hashCode() * (-1640531527);
                            int i11 = (hashCode ^ (hashCode >>> 16)) & i10;
                            Object obj2 = objArr[i11];
                            if (obj2 != null) {
                                if (obj2.equals(bVar)) {
                                    hVar.k(i11, i10, objArr);
                                } else {
                                    do {
                                        i11 = (i11 + 1) & i10;
                                        obj = objArr[i11];
                                        if (obj == null) {
                                        }
                                    } while (!obj.equals(bVar));
                                    hVar.k(i11, i10, objArr);
                                }
                                return true;
                            }
                        }
                        return false;
                    } finally {
                    }
                }
            default:
                boolean z5 = false;
                if (!this.f18387b) {
                    synchronized (this) {
                        try {
                            if (!this.f18387b) {
                                LinkedList linkedList = (LinkedList) this.f18388c;
                                if (linkedList != null && linkedList.remove(bVar)) {
                                    z5 = true;
                                }
                            }
                        } finally {
                        }
                    }
                }
                return z5;
        }
    }

    @Override // Xi.b
    public final void dispose() {
        switch (this.f18386a) {
            case 0:
                if (this.f18387b) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (!this.f18387b) {
                            this.f18387b = true;
                            h hVar = (h) this.f18388c;
                            ArrayList arrayList = null;
                            this.f18388c = null;
                            if (hVar != null) {
                                for (Object obj : (Object[]) hVar.f749e) {
                                    if (obj instanceof b) {
                                        try {
                                            ((b) obj).dispose();
                                        } catch (Throwable th2) {
                                            AbstractC2083t.O(th2);
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                            }
                                            arrayList.add(th2);
                                        }
                                    }
                                }
                                if (arrayList != null) {
                                    if (arrayList.size() != 1) {
                                        throw new Yi.a(arrayList);
                                    }
                                    throw c.b((Throwable) arrayList.get(0));
                                }
                            }
                        }
                    } finally {
                    }
                }
                return;
            default:
                if (this.f18387b) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (!this.f18387b) {
                            this.f18387b = true;
                            LinkedList linkedList = (LinkedList) this.f18388c;
                            ArrayList arrayList2 = null;
                            this.f18388c = null;
                            if (linkedList != null) {
                                Iterator it = linkedList.iterator();
                                while (it.hasNext()) {
                                    try {
                                        ((b) it.next()).dispose();
                                    } catch (Throwable th3) {
                                        AbstractC2083t.O(th3);
                                        if (arrayList2 == null) {
                                            arrayList2 = new ArrayList();
                                        }
                                        arrayList2.add(th3);
                                    }
                                }
                                if (arrayList2 != null) {
                                    if (arrayList2.size() != 1) {
                                        throw new Yi.a(arrayList2);
                                    }
                                    throw c.b((Throwable) arrayList2.get(0));
                                }
                            }
                        }
                    } finally {
                    }
                }
                return;
        }
    }

    public final boolean e(b bVar) {
        switch (this.f18386a) {
            case 0:
                if (d(bVar)) {
                    bVar.dispose();
                    break;
                }
                break;
            default:
                if (d(bVar)) {
                    ((m) bVar).dispose();
                    break;
                }
                break;
        }
        return true;
    }
}
