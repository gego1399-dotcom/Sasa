package com.google.gson.internal;

import A.J;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = new g();
    private final boolean allowNullValues;
    private final Comparator<? super K> comparator;
    private i entrySet;
    final m header;
    private k keySet;
    int modCount;
    m root;
    int size;

    public LinkedTreeMap() {
        this(NATURAL_ORDER, true);
    }

    private boolean equal(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private void rebalance(m mVar, boolean z5) {
        while (mVar != null) {
            m mVar2 = mVar.f33300b;
            m mVar3 = mVar.f33301c;
            int i10 = mVar2 != null ? mVar2.f33307i : 0;
            int i11 = mVar3 != null ? mVar3.f33307i : 0;
            int i12 = i10 - i11;
            if (i12 == -2) {
                m mVar4 = mVar3.f33300b;
                m mVar5 = mVar3.f33301c;
                int i13 = (mVar4 != null ? mVar4.f33307i : 0) - (mVar5 != null ? mVar5.f33307i : 0);
                if (i13 == -1 || (i13 == 0 && !z5)) {
                    rotateLeft(mVar);
                } else {
                    rotateRight(mVar3);
                    rotateLeft(mVar);
                }
                if (z5) {
                    return;
                }
            } else if (i12 == 2) {
                m mVar6 = mVar2.f33300b;
                m mVar7 = mVar2.f33301c;
                int i14 = (mVar6 != null ? mVar6.f33307i : 0) - (mVar7 != null ? mVar7.f33307i : 0);
                if (i14 == 1 || (i14 == 0 && !z5)) {
                    rotateRight(mVar);
                } else {
                    rotateLeft(mVar2);
                    rotateRight(mVar);
                }
                if (z5) {
                    return;
                }
            } else if (i12 == 0) {
                mVar.f33307i = i10 + 1;
                if (z5) {
                    return;
                }
            } else {
                mVar.f33307i = Math.max(i10, i11) + 1;
                if (!z5) {
                    return;
                }
            }
            mVar = mVar.f33299a;
        }
    }

    private void replaceInParent(m mVar, m mVar2) {
        m mVar3 = mVar.f33299a;
        mVar.f33299a = null;
        if (mVar2 != null) {
            mVar2.f33299a = mVar3;
        }
        if (mVar3 == null) {
            this.root = mVar2;
        } else if (mVar3.f33300b == mVar) {
            mVar3.f33300b = mVar2;
        } else {
            mVar3.f33301c = mVar2;
        }
    }

    private void rotateLeft(m mVar) {
        m mVar2 = mVar.f33300b;
        m mVar3 = mVar.f33301c;
        m mVar4 = mVar3.f33300b;
        m mVar5 = mVar3.f33301c;
        mVar.f33301c = mVar4;
        if (mVar4 != null) {
            mVar4.f33299a = mVar;
        }
        replaceInParent(mVar, mVar3);
        mVar3.f33300b = mVar;
        mVar.f33299a = mVar3;
        int max = Math.max(mVar2 != null ? mVar2.f33307i : 0, mVar4 != null ? mVar4.f33307i : 0) + 1;
        mVar.f33307i = max;
        mVar3.f33307i = Math.max(max, mVar5 != null ? mVar5.f33307i : 0) + 1;
    }

    private void rotateRight(m mVar) {
        m mVar2 = mVar.f33300b;
        m mVar3 = mVar.f33301c;
        m mVar4 = mVar2.f33300b;
        m mVar5 = mVar2.f33301c;
        mVar.f33300b = mVar5;
        if (mVar5 != null) {
            mVar5.f33299a = mVar;
        }
        replaceInParent(mVar, mVar2);
        mVar2.f33301c = mVar;
        mVar.f33299a = mVar2;
        int max = Math.max(mVar3 != null ? mVar3.f33307i : 0, mVar5 != null ? mVar5.f33307i : 0) + 1;
        mVar.f33307i = max;
        mVar2.f33307i = Math.max(max, mVar4 != null ? mVar4.f33307i : 0) + 1;
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        m mVar = this.header;
        mVar.f33303e = mVar;
        mVar.f33302d = mVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return findByObject(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        i iVar = this.entrySet;
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(this);
        this.entrySet = iVar2;
        return iVar2;
    }

    public m find(K k10, boolean z5) {
        int i10;
        m mVar;
        Comparator<? super K> comparator = this.comparator;
        m mVar2 = this.root;
        if (mVar2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) k10 : null;
            while (true) {
                J j10 = (Object) mVar2.f33304f;
                i10 = comparable != null ? comparable.compareTo(j10) : comparator.compare(k10, j10);
                if (i10 == 0) {
                    return mVar2;
                }
                m mVar3 = i10 < 0 ? mVar2.f33300b : mVar2.f33301c;
                if (mVar3 == null) {
                    break;
                }
                mVar2 = mVar3;
            }
        } else {
            i10 = 0;
        }
        m mVar4 = mVar2;
        if (!z5) {
            return null;
        }
        m mVar5 = this.header;
        if (mVar4 != null) {
            mVar = new m(this.allowNullValues, mVar4, k10, mVar5, mVar5.f33303e);
            if (i10 < 0) {
                mVar4.f33300b = mVar;
            } else {
                mVar4.f33301c = mVar;
            }
            rebalance(mVar4, true);
        } else {
            if (comparator == NATURAL_ORDER && !(k10 instanceof Comparable)) {
                throw new ClassCastException(k10.getClass().getName().concat(" is not Comparable"));
            }
            mVar = new m(this.allowNullValues, mVar4, k10, mVar5, mVar5.f33303e);
            this.root = mVar;
        }
        this.size++;
        this.modCount++;
        return mVar;
    }

    public m findByEntry(Map.Entry<?, ?> entry) {
        m findByObject = findByObject(entry.getKey());
        if (findByObject == null || !equal(findByObject.f33306h, entry.getValue())) {
            return null;
        }
        return findByObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m findByObject(Object obj) {
        if (obj != 0) {
            try {
                return find(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        m findByObject = findByObject(obj);
        if (findByObject != null) {
            return (V) findByObject.f33306h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        k kVar = this.keySet;
        if (kVar != null) {
            return kVar;
        }
        k kVar2 = new k(this);
        this.keySet = kVar2;
        return kVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v10) {
        if (k10 == null) {
            throw new NullPointerException("key == null");
        }
        if (v10 == null && !this.allowNullValues) {
            throw new NullPointerException("value == null");
        }
        m find = find(k10, true);
        V v11 = (V) find.f33306h;
        find.f33306h = v10;
        return v11;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m removeInternalByKey = removeInternalByKey(obj);
        if (removeInternalByKey != null) {
            return (V) removeInternalByKey.f33306h;
        }
        return null;
    }

    public void removeInternal(m mVar, boolean z5) {
        m mVar2;
        m mVar3;
        int i10;
        if (z5) {
            m mVar4 = mVar.f33303e;
            mVar4.f33302d = mVar.f33302d;
            mVar.f33302d.f33303e = mVar4;
        }
        m mVar5 = mVar.f33300b;
        m mVar6 = mVar.f33301c;
        m mVar7 = mVar.f33299a;
        int i11 = 0;
        if (mVar5 == null || mVar6 == null) {
            if (mVar5 != null) {
                replaceInParent(mVar, mVar5);
                mVar.f33300b = null;
            } else if (mVar6 != null) {
                replaceInParent(mVar, mVar6);
                mVar.f33301c = null;
            } else {
                replaceInParent(mVar, null);
            }
            rebalance(mVar7, false);
            this.size--;
            this.modCount++;
            return;
        }
        if (mVar5.f33307i > mVar6.f33307i) {
            m mVar8 = mVar5.f33301c;
            while (true) {
                m mVar9 = mVar8;
                mVar3 = mVar5;
                mVar5 = mVar9;
                if (mVar5 == null) {
                    break;
                } else {
                    mVar8 = mVar5.f33301c;
                }
            }
        } else {
            m mVar10 = mVar6.f33300b;
            while (true) {
                mVar2 = mVar6;
                mVar6 = mVar10;
                if (mVar6 == null) {
                    break;
                } else {
                    mVar10 = mVar6.f33300b;
                }
            }
            mVar3 = mVar2;
        }
        removeInternal(mVar3, false);
        m mVar11 = mVar.f33300b;
        if (mVar11 != null) {
            i10 = mVar11.f33307i;
            mVar3.f33300b = mVar11;
            mVar11.f33299a = mVar3;
            mVar.f33300b = null;
        } else {
            i10 = 0;
        }
        m mVar12 = mVar.f33301c;
        if (mVar12 != null) {
            i11 = mVar12.f33307i;
            mVar3.f33301c = mVar12;
            mVar12.f33299a = mVar3;
            mVar.f33301c = null;
        }
        mVar3.f33307i = Math.max(i10, i11) + 1;
        replaceInParent(mVar, mVar3);
    }

    public m removeInternalByKey(Object obj) {
        m findByObject = findByObject(obj);
        if (findByObject != null) {
            removeInternal(findByObject, true);
        }
        return findByObject;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedTreeMap(boolean z5) {
        this(NATURAL_ORDER, z5);
    }

    public LinkedTreeMap(Comparator<? super K> comparator, boolean z5) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator == null ? NATURAL_ORDER : comparator;
        this.allowNullValues = z5;
        this.header = new m(z5);
    }
}
