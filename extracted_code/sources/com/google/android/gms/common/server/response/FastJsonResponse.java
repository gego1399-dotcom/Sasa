package com.google.android.gms.common.server.response;

import A.B;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class FastJsonResponse {
    public static final Object d(Field field, Object obj) {
        Pb.a aVar = field.f29183k;
        if (aVar != null) {
            Preconditions.checkNotNull(aVar);
            StringToIntConverter stringToIntConverter = (StringToIntConverter) aVar;
            stringToIntConverter.getClass();
            obj = (String) stringToIntConverter.f29167c.get(((Integer) obj).intValue());
            if (obj == null && stringToIntConverter.f29166b.containsKey("gms_unknown")) {
                return "gms_unknown";
            }
        }
        return obj;
    }

    public static final void f(StringBuilder sb2, Field field, Object obj) {
        int i10 = field.f29174b;
        if (i10 == 11) {
            Class cls = field.f29180h;
            Preconditions.checkNotNull(cls);
            sb2.append(((FastJsonResponse) cls.cast(obj)).toString());
        } else {
            if (i10 != 7) {
                sb2.append(obj);
                return;
            }
            sb2.append("\"");
            sb2.append(JsonUtils.escapeString((String) obj));
            sb2.append("\"");
        }
    }

    public static final void g(String str) {
        if (Log.isLoggable("FastJsonResponse", 6)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 58);
            sb2.append("Output field (");
            sb2.append(str);
            sb2.append(") has a null value, but expected a primitive");
            Log.e("FastJsonResponse", sb2.toString());
        }
    }

    public void a(Field field, BigDecimal bigDecimal) {
        throw new UnsupportedOperationException("BigDecimal not supported");
    }

    public <T extends FastJsonResponse> void addConcreteTypeArrayInternal(Field field, String str, ArrayList<T> arrayList) {
        throw new UnsupportedOperationException("Concrete type array not supported");
    }

    public <T extends FastJsonResponse> void addConcreteTypeInternal(Field field, String str, T t9) {
        throw new UnsupportedOperationException("Concrete type not supported");
    }

    public void b(Field field, ArrayList arrayList) {
        throw new UnsupportedOperationException("BigDecimal list not supported");
    }

    public void c(Field field, ArrayList arrayList) {
        throw new UnsupportedOperationException("Boolean list not supported");
    }

    public final void e(Field field, Object obj) {
        int i10 = field.f29176d;
        Pb.a aVar = field.f29183k;
        Preconditions.checkNotNull(aVar);
        HashMap hashMap = ((StringToIntConverter) aVar).f29166b;
        Integer num = (Integer) hashMap.get((String) obj);
        if (num == null) {
            num = (Integer) hashMap.get("gms_unknown");
        }
        Object checkNotNull = Preconditions.checkNotNull(num);
        String str = field.f29178f;
        switch (i10) {
            case 0:
                if (checkNotNull != null) {
                    setIntegerInternal(field, str, ((Integer) checkNotNull).intValue());
                    return;
                } else {
                    g(str);
                    return;
                }
            case 1:
                i(field, (BigInteger) checkNotNull);
                return;
            case 2:
                if (checkNotNull != null) {
                    setLongInternal(field, str, ((Long) checkNotNull).longValue());
                    return;
                } else {
                    g(str);
                    return;
                }
            case 3:
            default:
                throw new IllegalStateException(B.j(i10, "Unsupported type for conversion: ", new StringBuilder(String.valueOf(i10).length() + 33)));
            case 4:
                if (checkNotNull != null) {
                    n(field, ((Double) checkNotNull).doubleValue());
                    return;
                } else {
                    g(str);
                    return;
                }
            case 5:
                a(field, (BigDecimal) checkNotNull);
                return;
            case 6:
                if (checkNotNull != null) {
                    setBooleanInternal(field, str, ((Boolean) checkNotNull).booleanValue());
                    return;
                } else {
                    g(str);
                    return;
                }
            case 7:
                setStringInternal(field, str, (String) checkNotNull);
                return;
            case 8:
            case 9:
                if (checkNotNull != null) {
                    setDecodedBytesInternal(field, str, (byte[]) checkNotNull);
                    return;
                } else {
                    g(str);
                    return;
                }
        }
    }

    public abstract Map<String, Field<?, ?>> getFieldMappings();

    public Object getFieldValue(Field field) {
        String str = field.f29178f;
        if (field.f29180h == null) {
            return getValueObject(str);
        }
        Preconditions.checkState(getValueObject(str) == null, "Concrete field shouldn't be value object: %s", str);
        try {
            char upperCase = Character.toUpperCase(str.charAt(0));
            String substring = str.substring(1);
            StringBuilder sb2 = new StringBuilder(String.valueOf(upperCase).length() + 3 + String.valueOf(substring).length());
            sb2.append("get");
            sb2.append(upperCase);
            sb2.append(substring);
            return getClass().getMethod(sb2.toString(), null).invoke(this, null);
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    public abstract Object getValueObject(String str);

    public void h(Field field, ArrayList arrayList) {
        throw new UnsupportedOperationException("Integer list not supported");
    }

    public void i(Field field, BigInteger bigInteger) {
        throw new UnsupportedOperationException("BigInteger not supported");
    }

    public boolean isFieldSet(Field field) {
        if (field.f29176d != 11) {
            return isPrimitiveFieldSet(field.f29178f);
        }
        if (field.f29177e) {
            throw new UnsupportedOperationException("Concrete type arrays not supported");
        }
        throw new UnsupportedOperationException("Concrete types not supported");
    }

    public abstract boolean isPrimitiveFieldSet(String str);

    public void j(Field field, ArrayList arrayList) {
        throw new UnsupportedOperationException("BigInteger list not supported");
    }

    public void k(Field field, ArrayList arrayList) {
        throw new UnsupportedOperationException("Long list not supported");
    }

    public void l(Field field, float f6) {
        throw new UnsupportedOperationException("Float not supported");
    }

    public void m(Field field, ArrayList arrayList) {
        throw new UnsupportedOperationException("Float list not supported");
    }

    public void n(Field field, double d7) {
        throw new UnsupportedOperationException("Double not supported");
    }

    public void o(Field field, ArrayList arrayList) {
        throw new UnsupportedOperationException("Double list not supported");
    }

    public void setBooleanInternal(Field<?, ?> field, String str, boolean z5) {
        throw new UnsupportedOperationException("Boolean not supported");
    }

    public void setDecodedBytesInternal(Field<?, ?> field, String str, byte[] bArr) {
        throw new UnsupportedOperationException("byte[] not supported");
    }

    public void setIntegerInternal(Field<?, ?> field, String str, int i10) {
        throw new UnsupportedOperationException("Integer not supported");
    }

    public void setLongInternal(Field<?, ?> field, String str, long j10) {
        throw new UnsupportedOperationException("Long not supported");
    }

    public void setStringInternal(Field<?, ?> field, String str, String str2) {
        throw new UnsupportedOperationException("String not supported");
    }

    public void setStringMapInternal(Field<?, ?> field, String str, Map<String, String> map) {
        throw new UnsupportedOperationException("String map not supported");
    }

    public void setStringsInternal(Field<?, ?> field, String str, ArrayList<String> arrayList) {
        throw new UnsupportedOperationException("String list not supported");
    }

    public String toString() {
        Map<String, Field<?, ?>> fieldMappings = getFieldMappings();
        StringBuilder sb2 = new StringBuilder(100);
        for (String str : fieldMappings.keySet()) {
            Field<?, ?> field = fieldMappings.get(str);
            if (isFieldSet(field)) {
                Object d7 = d(field, getFieldValue(field));
                if (sb2.length() == 0) {
                    sb2.append("{");
                } else {
                    sb2.append(",");
                }
                sb2.append("\"");
                sb2.append(str);
                sb2.append("\":");
                if (d7 != null) {
                    switch (field.f29176d) {
                        case 8:
                            sb2.append("\"");
                            sb2.append(Base64Utils.encode((byte[]) d7));
                            sb2.append("\"");
                            break;
                        case 9:
                            sb2.append("\"");
                            sb2.append(Base64Utils.encodeUrlSafe((byte[]) d7));
                            sb2.append("\"");
                            break;
                        case 10:
                            MapUtils.writeStringMapToJson(sb2, (HashMap) d7);
                            break;
                        default:
                            if (field.f29175c) {
                                ArrayList arrayList = (ArrayList) d7;
                                sb2.append("[");
                                int size = arrayList.size();
                                for (int i10 = 0; i10 < size; i10++) {
                                    if (i10 > 0) {
                                        sb2.append(",");
                                    }
                                    Object obj = arrayList.get(i10);
                                    if (obj != null) {
                                        f(sb2, field, obj);
                                    }
                                }
                                sb2.append("]");
                                break;
                            } else {
                                f(sb2, field, d7);
                                break;
                            }
                    }
                } else {
                    sb2.append("null");
                }
            }
        }
        if (sb2.length() > 0) {
            sb2.append("}");
        } else {
            sb2.append("{}");
        }
        return sb2.toString();
    }

    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final j CREATOR = new j();

        /* renamed from: a, reason: collision with root package name */
        public final int f29173a;

        /* renamed from: b, reason: collision with root package name */
        public final int f29174b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f29175c;

        /* renamed from: d, reason: collision with root package name */
        public final int f29176d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f29177e;

        /* renamed from: f, reason: collision with root package name */
        public final String f29178f;

        /* renamed from: g, reason: collision with root package name */
        public final int f29179g;

        /* renamed from: h, reason: collision with root package name */
        public final Class f29180h;

        /* renamed from: i, reason: collision with root package name */
        public final String f29181i;

        /* renamed from: j, reason: collision with root package name */
        public zan f29182j;

        /* renamed from: k, reason: collision with root package name */
        public final Pb.a f29183k;

        public Field(int i10, int i11, boolean z5, int i12, boolean z6, String str, int i13, String str2, zaa zaaVar) {
            this.f29173a = i10;
            this.f29174b = i11;
            this.f29175c = z5;
            this.f29176d = i12;
            this.f29177e = z6;
            this.f29178f = str;
            this.f29179g = i13;
            if (str2 == null) {
                this.f29180h = null;
                this.f29181i = null;
            } else {
                this.f29180h = SafeParcelResponse.class;
                this.f29181i = str2;
            }
            if (zaaVar == null) {
                this.f29183k = null;
                return;
            }
            StringToIntConverter stringToIntConverter = zaaVar.f29169b;
            if (stringToIntConverter == null) {
                throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
            }
            this.f29183k = stringToIntConverter;
        }

        public static Field<byte[], byte[]> forBase64(String str, int i10) {
            return new Field<>(8, false, 8, false, str, i10, null, null);
        }

        public static Field<Boolean, Boolean> forBoolean(String str, int i10) {
            return new Field<>(6, false, 6, false, str, i10, null, null);
        }

        public static <T extends FastJsonResponse> Field<T, T> forConcreteType(String str, int i10, Class<T> cls) {
            return new Field<>(11, false, 11, false, str, i10, cls, null);
        }

        public static <T extends FastJsonResponse> Field<ArrayList<T>, ArrayList<T>> forConcreteTypeArray(String str, int i10, Class<T> cls) {
            return new Field<>(11, true, 11, true, str, i10, cls, null);
        }

        public static Field<Double, Double> forDouble(String str, int i10) {
            return new Field<>(4, false, 4, false, str, i10, null, null);
        }

        public static Field<Float, Float> forFloat(String str, int i10) {
            return new Field<>(3, false, 3, false, str, i10, null, null);
        }

        public static Field<Integer, Integer> forInteger(String str, int i10) {
            return new Field<>(0, false, 0, false, str, i10, null, null);
        }

        public static Field<Long, Long> forLong(String str, int i10) {
            return new Field<>(2, false, 2, false, str, i10, null, null);
        }

        public static Field<String, String> forString(String str, int i10) {
            return new Field<>(7, false, 7, false, str, i10, null, null);
        }

        public static Field<HashMap<String, String>, HashMap<String, String>> forStringMap(String str, int i10) {
            return new Field<>(10, false, 10, false, str, i10, null, null);
        }

        public static Field<ArrayList<String>, ArrayList<String>> forStrings(String str, int i10) {
            return new Field<>(7, true, 7, true, str, i10, null, null);
        }

        public static Field withConverter(String str, int i10, Pb.a aVar, boolean z5) {
            aVar.getClass();
            return new Field(7, z5, 0, false, str, i10, null, aVar);
        }

        public final FastJsonResponse f() {
            Class cls = this.f29180h;
            Preconditions.checkNotNull(cls);
            if (cls != SafeParcelResponse.class) {
                return (FastJsonResponse) cls.newInstance();
            }
            String str = this.f29181i;
            Preconditions.checkNotNull(str);
            Preconditions.checkNotNull(this.f29182j, "The field mapping dictionary must be set if the concrete type is a SafeParcelResponse object.");
            return new SafeParcelResponse(this.f29182j, str);
        }

        public int getSafeParcelableFieldId() {
            return this.f29179g;
        }

        public final String toString() {
            Objects.ToStringHelper add = Objects.toStringHelper(this).add("versionCode", Integer.valueOf(this.f29173a)).add("typeIn", Integer.valueOf(this.f29174b)).add("typeInArray", Boolean.valueOf(this.f29175c)).add("typeOut", Integer.valueOf(this.f29176d)).add("typeOutArray", Boolean.valueOf(this.f29177e)).add("outputFieldName", this.f29178f).add("safeParcelFieldId", Integer.valueOf(this.f29179g));
            String str = this.f29181i;
            if (str == null) {
                str = null;
            }
            Objects.ToStringHelper add2 = add.add("concreteTypeName", str);
            Class cls = this.f29180h;
            if (cls != null) {
                add2.add("concreteType.class", cls.getCanonicalName());
            }
            Pb.a aVar = this.f29183k;
            if (aVar != null) {
                add2.add("converterName", aVar.getClass().getCanonicalName());
            }
            return add2.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            int V0 = za.f.V0(20293, parcel);
            za.f.U0(parcel, 1, 4);
            parcel.writeInt(this.f29173a);
            za.f.U0(parcel, 2, 4);
            parcel.writeInt(this.f29174b);
            za.f.U0(parcel, 3, 4);
            parcel.writeInt(this.f29175c ? 1 : 0);
            za.f.U0(parcel, 4, 4);
            parcel.writeInt(this.f29176d);
            za.f.U0(parcel, 5, 4);
            parcel.writeInt(this.f29177e ? 1 : 0);
            za.f.P0(parcel, 6, this.f29178f, false);
            int safeParcelableFieldId = getSafeParcelableFieldId();
            za.f.U0(parcel, 7, 4);
            parcel.writeInt(safeParcelableFieldId);
            zaa zaaVar = null;
            String str = this.f29181i;
            if (str == null) {
                str = null;
            }
            za.f.P0(parcel, 8, str, false);
            Pb.a aVar = this.f29183k;
            if (aVar != null) {
                if (!(aVar instanceof StringToIntConverter)) {
                    throw new IllegalArgumentException("Unsupported safe parcelable field converter class.");
                }
                zaaVar = new zaa((StringToIntConverter) aVar);
            }
            za.f.O0(parcel, 9, zaaVar, i10);
            za.f.W0(V0, parcel);
        }

        public Field(int i10, boolean z5, int i11, boolean z6, String str, int i12, Class cls, Pb.a aVar) {
            this.f29173a = 1;
            this.f29174b = i10;
            this.f29175c = z5;
            this.f29176d = i11;
            this.f29177e = z6;
            this.f29178f = str;
            this.f29179g = i12;
            this.f29180h = cls;
            if (cls == null) {
                this.f29181i = null;
            } else {
                this.f29181i = cls.getCanonicalName();
            }
            this.f29183k = aVar;
        }
    }
}
