package Mi;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class j implements Map.Entry, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10339a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10340b;

    /* renamed from: c, reason: collision with root package name */
    public Object f10341c;

    public /* synthetic */ j(int i10, Object obj, Object obj2) {
        this.f10339a = i10;
        this.f10340b = obj;
        this.f10341c = obj2;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        switch (this.f10339a) {
            case 0:
                if (obj == null || !(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return Intrinsics.areEqual(entry.getKey(), this.f10340b) && Intrinsics.areEqual(entry.getValue(), this.f10341c);
            case 1:
                Map.Entry entry2 = obj instanceof Map.Entry ? (Map.Entry) obj : null;
                return entry2 != null && Intrinsics.areEqual(entry2.getKey(), this.f10340b) && Intrinsics.areEqual(entry2.getValue(), getValue());
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.f10339a) {
        }
        return this.f10340b;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        switch (this.f10339a) {
        }
        return this.f10341c;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        switch (this.f10339a) {
            case 0:
                Object obj = this.f10340b;
                Intrinsics.checkNotNull(obj);
                int hashCode = obj.hashCode() + 527;
                Object obj2 = this.f10341c;
                Intrinsics.checkNotNull(obj2);
                return obj2.hashCode() + hashCode;
            case 1:
                Object obj3 = this.f10340b;
                int hashCode2 = obj3 != null ? obj3.hashCode() : 0;
                Object value = getValue();
                return (value != null ? value.hashCode() : 0) ^ hashCode2;
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.f10339a) {
            case 0:
                this.f10341c = obj;
                return obj;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public String toString() {
        switch (this.f10339a) {
            case 0:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f10340b);
                sb2.append('=');
                sb2.append(this.f10341c);
                return sb2.toString();
            case 1:
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.f10340b);
                sb3.append('=');
                sb3.append(getValue());
                return sb3.toString();
            default:
                return super.toString();
        }
    }
}
