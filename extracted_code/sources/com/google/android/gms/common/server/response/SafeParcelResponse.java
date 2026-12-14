package com.google.android.gms.common.server.response;

import A.B;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.room.I;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import lc.m;

/* loaded from: classes3.dex */
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new m(27);

    /* renamed from: a, reason: collision with root package name */
    public final int f29202a;

    /* renamed from: b, reason: collision with root package name */
    public final Parcel f29203b;

    /* renamed from: c, reason: collision with root package name */
    public final int f29204c;

    /* renamed from: d, reason: collision with root package name */
    public final zan f29205d;

    /* renamed from: e, reason: collision with root package name */
    public final String f29206e;

    /* renamed from: f, reason: collision with root package name */
    public int f29207f;

    /* renamed from: g, reason: collision with root package name */
    public int f29208g;

    public SafeParcelResponse(int i10, Parcel parcel, zan zanVar) {
        this.f29202a = i10;
        this.f29203b = (Parcel) Preconditions.checkNotNull(parcel);
        this.f29204c = 2;
        this.f29205d = zanVar;
        this.f29206e = zanVar == null ? null : zanVar.f29217c;
        this.f29207f = 2;
    }

    public static <T extends FastJsonResponse & SafeParcelable> SafeParcelResponse from(T t9) {
        String str;
        zaa zaaVar;
        String str2 = (String) Preconditions.checkNotNull(t9.getClass().getCanonicalName());
        zan zanVar = new zan(t9.getClass());
        q(zanVar, t9);
        HashMap hashMap = zanVar.f29216b;
        for (String str3 : hashMap.keySet()) {
            Map map = (Map) hashMap.get(str3);
            HashMap hashMap2 = new HashMap();
            for (String str4 : map.keySet()) {
                FastJsonResponse.Field field = (FastJsonResponse.Field) map.get(str4);
                int i10 = field.f29173a;
                int i11 = field.f29174b;
                boolean z5 = field.f29175c;
                int i12 = field.f29176d;
                boolean z6 = field.f29177e;
                String str5 = field.f29178f;
                int i13 = field.f29179g;
                String str6 = field.f29181i;
                Pb.a aVar = field.f29183k;
                if (aVar == null) {
                    str = str6;
                    zaaVar = null;
                } else {
                    str = str6;
                    if (!(aVar instanceof StringToIntConverter)) {
                        throw new IllegalArgumentException("Unsupported safe parcelable field converter class.");
                    }
                    zaaVar = new zaa((StringToIntConverter) aVar);
                }
                hashMap2.put(str4, new FastJsonResponse.Field(i10, i11, z5, i12, z6, str5, i13, str, zaaVar));
            }
            hashMap.put(str3, hashMap2);
        }
        zanVar.f();
        return new SafeParcelResponse(t9, zanVar, str2);
    }

    public static void q(zan zanVar, FastJsonResponse fastJsonResponse) {
        Class<?> cls = fastJsonResponse.getClass();
        Object checkNotNull = Preconditions.checkNotNull(cls.getCanonicalName());
        HashMap hashMap = zanVar.f29216b;
        if (hashMap.containsKey(checkNotNull)) {
            return;
        }
        Map<String, FastJsonResponse.Field<?, ?>> fieldMappings = fastJsonResponse.getFieldMappings();
        hashMap.put((String) Preconditions.checkNotNull(cls.getCanonicalName()), fieldMappings);
        Iterator<String> it = fieldMappings.keySet().iterator();
        while (it.hasNext()) {
            Class cls2 = fieldMappings.get(it.next()).f29180h;
            if (cls2 != null) {
                try {
                    q(zanVar, (FastJsonResponse) cls2.newInstance());
                } catch (IllegalAccessException e10) {
                    throw new IllegalStateException("Could not access object of type ".concat(String.valueOf(((Class) Preconditions.checkNotNull(cls2)).getCanonicalName())), e10);
                } catch (InstantiationException e11) {
                    throw new IllegalStateException("Could not instantiate an object of type ".concat(String.valueOf(((Class) Preconditions.checkNotNull(cls2)).getCanonicalName())), e11);
                }
            }
        }
    }

    public static void s(StringBuilder sb2, Map map, Parcel parcel) {
        BigInteger bigInteger;
        Parcel obtain;
        BigInteger[] bigIntegerArr;
        long[] createLongArray;
        float[] createFloatArray;
        double[] createDoubleArray;
        BigDecimal[] bigDecimalArr;
        boolean[] createBooleanArray;
        Parcel[] parcelArr;
        BigInteger bigInteger2;
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((FastJsonResponse.Field) entry.getValue()).getSafeParcelableFieldId(), entry);
        }
        sb2.append('{');
        int V1 = I.V1(parcel);
        boolean z5 = false;
        while (parcel.dataPosition() < V1) {
            int readInt = parcel.readInt();
            Map.Entry entry2 = (Map.Entry) sparseArray.get((char) readInt);
            if (entry2 != null) {
                if (z5) {
                    sb2.append(",");
                }
                String str = (String) entry2.getKey();
                FastJsonResponse.Field field = (FastJsonResponse.Field) entry2.getValue();
                sb2.append("\"");
                sb2.append(str);
                sb2.append("\":");
                Pb.a aVar = field.f29183k;
                String str2 = field.f29181i;
                int i10 = field.f29176d;
                if (aVar != null) {
                    switch (i10) {
                        case 0:
                            u(sb2, field, FastJsonResponse.d(field, Integer.valueOf(I.C1(parcel, readInt))));
                            break;
                        case 1:
                            int F12 = I.F1(parcel, readInt);
                            int dataPosition = parcel.dataPosition();
                            if (F12 == 0) {
                                bigInteger2 = null;
                            } else {
                                byte[] createByteArray = parcel.createByteArray();
                                parcel.setDataPosition(dataPosition + F12);
                                bigInteger2 = new BigInteger(createByteArray);
                            }
                            u(sb2, field, FastJsonResponse.d(field, bigInteger2));
                            break;
                        case 2:
                            u(sb2, field, FastJsonResponse.d(field, Long.valueOf(I.D1(parcel, readInt))));
                            break;
                        case 3:
                            u(sb2, field, FastJsonResponse.d(field, Float.valueOf(I.z1(parcel, readInt))));
                            break;
                        case 4:
                            u(sb2, field, FastJsonResponse.d(field, Double.valueOf(I.y1(parcel, readInt))));
                            break;
                        case 5:
                            u(sb2, field, FastJsonResponse.d(field, I.b0(parcel, readInt)));
                            break;
                        case 6:
                            u(sb2, field, FastJsonResponse.d(field, Boolean.valueOf(I.w1(parcel, readInt))));
                            break;
                        case 7:
                            u(sb2, field, FastJsonResponse.d(field, I.t0(parcel, readInt)));
                            break;
                        case 8:
                        case 9:
                            u(sb2, field, FastJsonResponse.d(field, I.d0(parcel, readInt)));
                            break;
                        case 10:
                            Bundle c0 = I.c0(parcel, readInt);
                            HashMap hashMap = new HashMap();
                            for (String str3 : c0.keySet()) {
                                hashMap.put(str3, (String) Preconditions.checkNotNull(c0.getString(str3)));
                            }
                            u(sb2, field, FastJsonResponse.d(field, hashMap));
                            break;
                        case 11:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            throw new IllegalArgumentException(B.j(i10, "Unknown field out type = ", new StringBuilder(String.valueOf(i10).length() + 25)));
                    }
                } else if (field.f29177e) {
                    sb2.append("[");
                    switch (i10) {
                        case 0:
                            ArrayUtils.writeArray(sb2, I.m0(parcel, readInt));
                            break;
                        case 1:
                            int F13 = I.F1(parcel, readInt);
                            int dataPosition2 = parcel.dataPosition();
                            if (F13 == 0) {
                                bigIntegerArr = null;
                            } else {
                                int readInt2 = parcel.readInt();
                                bigIntegerArr = new BigInteger[readInt2];
                                for (int i11 = 0; i11 < readInt2; i11++) {
                                    bigIntegerArr[i11] = new BigInteger(parcel.createByteArray());
                                }
                                parcel.setDataPosition(dataPosition2 + F13);
                            }
                            ArrayUtils.writeArray(sb2, bigIntegerArr);
                            break;
                        case 2:
                            int F14 = I.F1(parcel, readInt);
                            int dataPosition3 = parcel.dataPosition();
                            if (F14 == 0) {
                                createLongArray = null;
                            } else {
                                createLongArray = parcel.createLongArray();
                                parcel.setDataPosition(dataPosition3 + F14);
                            }
                            ArrayUtils.writeArray(sb2, createLongArray);
                            break;
                        case 3:
                            int F15 = I.F1(parcel, readInt);
                            int dataPosition4 = parcel.dataPosition();
                            if (F15 == 0) {
                                createFloatArray = null;
                            } else {
                                createFloatArray = parcel.createFloatArray();
                                parcel.setDataPosition(dataPosition4 + F15);
                            }
                            ArrayUtils.writeArray(sb2, createFloatArray);
                            break;
                        case 4:
                            int F16 = I.F1(parcel, readInt);
                            int dataPosition5 = parcel.dataPosition();
                            if (F16 == 0) {
                                createDoubleArray = null;
                            } else {
                                createDoubleArray = parcel.createDoubleArray();
                                parcel.setDataPosition(dataPosition5 + F16);
                            }
                            ArrayUtils.writeArray(sb2, createDoubleArray);
                            break;
                        case 5:
                            int F17 = I.F1(parcel, readInt);
                            int dataPosition6 = parcel.dataPosition();
                            if (F17 == 0) {
                                bigDecimalArr = null;
                            } else {
                                int readInt3 = parcel.readInt();
                                bigDecimalArr = new BigDecimal[readInt3];
                                for (int i12 = 0; i12 < readInt3; i12++) {
                                    bigDecimalArr[i12] = new BigDecimal(new BigInteger(parcel.createByteArray()), parcel.readInt());
                                }
                                parcel.setDataPosition(dataPosition6 + F17);
                            }
                            ArrayUtils.writeArray(sb2, bigDecimalArr);
                            break;
                        case 6:
                            int F18 = I.F1(parcel, readInt);
                            int dataPosition7 = parcel.dataPosition();
                            if (F18 == 0) {
                                createBooleanArray = null;
                            } else {
                                createBooleanArray = parcel.createBooleanArray();
                                parcel.setDataPosition(dataPosition7 + F18);
                            }
                            ArrayUtils.writeArray(sb2, createBooleanArray);
                            break;
                        case 7:
                            ArrayUtils.writeStringArray(sb2, I.u0(parcel, readInt));
                            break;
                        case 8:
                        case 9:
                        case 10:
                            throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                        case 11:
                            int F19 = I.F1(parcel, readInt);
                            int dataPosition8 = parcel.dataPosition();
                            if (F19 == 0) {
                                parcelArr = null;
                            } else {
                                int readInt4 = parcel.readInt();
                                Parcel[] parcelArr2 = new Parcel[readInt4];
                                for (int i13 = 0; i13 < readInt4; i13++) {
                                    int readInt5 = parcel.readInt();
                                    if (readInt5 != 0) {
                                        int dataPosition9 = parcel.dataPosition();
                                        Parcel obtain2 = Parcel.obtain();
                                        obtain2.appendFrom(parcel, dataPosition9, readInt5);
                                        parcelArr2[i13] = obtain2;
                                        parcel.setDataPosition(dataPosition9 + readInt5);
                                    } else {
                                        parcelArr2[i13] = null;
                                    }
                                }
                                parcel.setDataPosition(dataPosition8 + F19);
                                parcelArr = parcelArr2;
                            }
                            int length = parcelArr.length;
                            for (int i14 = 0; i14 < length; i14++) {
                                if (i14 > 0) {
                                    sb2.append(",");
                                }
                                parcelArr[i14].setDataPosition(0);
                                Preconditions.checkNotNull(str2);
                                Preconditions.checkNotNull(field.f29182j);
                                s(sb2, (Map) Preconditions.checkNotNull((Map) field.f29182j.f29216b.get(str2)), parcelArr[i14]);
                            }
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out.");
                    }
                    sb2.append("]");
                } else {
                    switch (i10) {
                        case 0:
                            sb2.append(I.C1(parcel, readInt));
                            break;
                        case 1:
                            int F110 = I.F1(parcel, readInt);
                            int dataPosition10 = parcel.dataPosition();
                            if (F110 == 0) {
                                bigInteger = null;
                            } else {
                                byte[] createByteArray2 = parcel.createByteArray();
                                parcel.setDataPosition(dataPosition10 + F110);
                                bigInteger = new BigInteger(createByteArray2);
                            }
                            sb2.append(bigInteger);
                            break;
                        case 2:
                            sb2.append(I.D1(parcel, readInt));
                            break;
                        case 3:
                            sb2.append(I.z1(parcel, readInt));
                            break;
                        case 4:
                            sb2.append(I.y1(parcel, readInt));
                            break;
                        case 5:
                            sb2.append(I.b0(parcel, readInt));
                            break;
                        case 6:
                            sb2.append(I.w1(parcel, readInt));
                            break;
                        case 7:
                            String t02 = I.t0(parcel, readInt);
                            sb2.append("\"");
                            sb2.append(JsonUtils.escapeString(t02));
                            sb2.append("\"");
                            break;
                        case 8:
                            byte[] d02 = I.d0(parcel, readInt);
                            sb2.append("\"");
                            sb2.append(Base64Utils.encode(d02));
                            sb2.append("\"");
                            break;
                        case 9:
                            byte[] d03 = I.d0(parcel, readInt);
                            sb2.append("\"");
                            sb2.append(Base64Utils.encodeUrlSafe(d03));
                            sb2.append("\"");
                            break;
                        case 10:
                            Bundle c02 = I.c0(parcel, readInt);
                            Set<String> keySet = c02.keySet();
                            sb2.append("{");
                            boolean z6 = true;
                            for (String str4 : keySet) {
                                if (!z6) {
                                    sb2.append(",");
                                }
                                sb2.append("\"");
                                sb2.append(str4);
                                sb2.append("\":\"");
                                sb2.append(JsonUtils.escapeString(c02.getString(str4)));
                                sb2.append("\"");
                                z6 = false;
                            }
                            sb2.append("}");
                            break;
                        case 11:
                            int F111 = I.F1(parcel, readInt);
                            int dataPosition11 = parcel.dataPosition();
                            if (F111 == 0) {
                                obtain = null;
                            } else {
                                obtain = Parcel.obtain();
                                obtain.appendFrom(parcel, dataPosition11, F111);
                                parcel.setDataPosition(dataPosition11 + F111);
                            }
                            obtain.setDataPosition(0);
                            Preconditions.checkNotNull(str2);
                            Preconditions.checkNotNull(field.f29182j);
                            s(sb2, (Map) Preconditions.checkNotNull((Map) field.f29182j.f29216b.get(str2)), obtain);
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out");
                    }
                }
                z5 = true;
            }
        }
        if (parcel.dataPosition() != V1) {
            throw new Jb.a(B.j(V1, "Overread allowed size end=", new StringBuilder(String.valueOf(V1).length() + 26)), parcel);
        }
        sb2.append('}');
    }

    public static final void t(StringBuilder sb2, int i10, Object obj) {
        switch (i10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb2.append(obj);
                return;
            case 7:
                sb2.append("\"");
                sb2.append(JsonUtils.escapeString(Preconditions.checkNotNull(obj).toString()));
                sb2.append("\"");
                return;
            case 8:
                sb2.append("\"");
                sb2.append(Base64Utils.encode((byte[]) obj));
                sb2.append("\"");
                return;
            case 9:
                sb2.append("\"");
                sb2.append(Base64Utils.encodeUrlSafe((byte[]) obj));
                sb2.append("\"");
                return;
            case 10:
                MapUtils.writeStringMapToJson(sb2, (HashMap) Preconditions.checkNotNull(obj));
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                throw new IllegalArgumentException(B.j(i10, "Unknown type = ", new StringBuilder(String.valueOf(i10).length() + 15)));
        }
    }

    public static final void u(StringBuilder sb2, FastJsonResponse.Field field, Object obj) {
        boolean z5 = field.f29175c;
        int i10 = field.f29174b;
        if (!z5) {
            t(sb2, i10, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb2.append("[");
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 != 0) {
                sb2.append(",");
            }
            t(sb2, i10, arrayList.get(i11));
        }
        sb2.append("]");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void a(FastJsonResponse.Field field, BigDecimal bigDecimal) {
        r(field);
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        Parcel parcel = this.f29203b;
        if (bigDecimal == null) {
            za.f.U0(parcel, safeParcelableFieldId, 0);
            return;
        }
        int V0 = za.f.V0(safeParcelableFieldId, parcel);
        parcel.writeByteArray(bigDecimal.unscaledValue().toByteArray());
        parcel.writeInt(bigDecimal.scale());
        za.f.W0(V0, parcel);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void addConcreteTypeArrayInternal(FastJsonResponse.Field field, String str, ArrayList arrayList) {
        r(field);
        ArrayList arrayList2 = new ArrayList();
        ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList2.add(((SafeParcelResponse) ((FastJsonResponse) arrayList.get(i10))).p());
        }
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        Parcel parcel = this.f29203b;
        int V0 = za.f.V0(safeParcelableFieldId, parcel);
        int size2 = arrayList2.size();
        parcel.writeInt(size2);
        for (int i11 = 0; i11 < size2; i11++) {
            Parcel parcel2 = (Parcel) arrayList2.get(i11);
            if (parcel2 != null) {
                parcel.writeInt(parcel2.dataSize());
                parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        za.f.W0(V0, parcel);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void addConcreteTypeInternal(FastJsonResponse.Field field, String str, FastJsonResponse fastJsonResponse) {
        r(field);
        Parcel p10 = ((SafeParcelResponse) fastJsonResponse).p();
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        Parcel parcel = this.f29203b;
        if (p10 == null) {
            za.f.U0(parcel, safeParcelableFieldId, 0);
            return;
        }
        int V0 = za.f.V0(safeParcelableFieldId, parcel);
        parcel.appendFrom(p10, 0, p10.dataSize());
        za.f.W0(V0, parcel);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void b(FastJsonResponse.Field field, ArrayList arrayList) {
        r(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        BigDecimal[] bigDecimalArr = new BigDecimal[size];
        for (int i10 = 0; i10 < size; i10++) {
            bigDecimalArr[i10] = (BigDecimal) arrayList.get(i10);
        }
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        Parcel parcel = this.f29203b;
        int V0 = za.f.V0(safeParcelableFieldId, parcel);
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeByteArray(bigDecimalArr[i11].unscaledValue().toByteArray());
            parcel.writeInt(bigDecimalArr[i11].scale());
        }
        za.f.W0(V0, parcel);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void c(FastJsonResponse.Field field, ArrayList arrayList) {
        r(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        boolean[] zArr = new boolean[size];
        for (int i10 = 0; i10 < size; i10++) {
            zArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue();
        }
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        Parcel parcel = this.f29203b;
        int V0 = za.f.V0(safeParcelableFieldId, parcel);
        parcel.writeBooleanArray(zArr);
        za.f.W0(V0, parcel);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final Map getFieldMappings() {
        zan zanVar = this.f29205d;
        if (zanVar == null) {
            return null;
        }
        return (Map) zanVar.f29216b.get((String) Preconditions.checkNotNull(this.f29206e));
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final Object getValueObject(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void h(FastJsonResponse.Field field, ArrayList arrayList) {
        r(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = ((Integer) arrayList.get(i10)).intValue();
        }
        za.f.K0(this.f29203b, field.getSafeParcelableFieldId(), iArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void i(FastJsonResponse.Field field, BigInteger bigInteger) {
        r(field);
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        Parcel parcel = this.f29203b;
        if (bigInteger == null) {
            za.f.U0(parcel, safeParcelableFieldId, 0);
            return;
        }
        int V0 = za.f.V0(safeParcelableFieldId, parcel);
        parcel.writeByteArray(bigInteger.toByteArray());
        za.f.W0(V0, parcel);
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean isPrimitiveFieldSet(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void j(FastJsonResponse.Field field, ArrayList arrayList) {
        r(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        BigInteger[] bigIntegerArr = new BigInteger[size];
        for (int i10 = 0; i10 < size; i10++) {
            bigIntegerArr[i10] = (BigInteger) arrayList.get(i10);
        }
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        Parcel parcel = this.f29203b;
        int V0 = za.f.V0(safeParcelableFieldId, parcel);
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeByteArray(bigIntegerArr[i11].toByteArray());
        }
        za.f.W0(V0, parcel);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void k(FastJsonResponse.Field field, ArrayList arrayList) {
        r(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        long[] jArr = new long[size];
        for (int i10 = 0; i10 < size; i10++) {
            jArr[i10] = ((Long) arrayList.get(i10)).longValue();
        }
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        Parcel parcel = this.f29203b;
        int V0 = za.f.V0(safeParcelableFieldId, parcel);
        parcel.writeLongArray(jArr);
        za.f.W0(V0, parcel);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void l(FastJsonResponse.Field field, float f6) {
        r(field);
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        Parcel parcel = this.f29203b;
        za.f.U0(parcel, safeParcelableFieldId, 4);
        parcel.writeFloat(f6);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void m(FastJsonResponse.Field field, ArrayList arrayList) {
        r(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        float[] fArr = new float[size];
        for (int i10 = 0; i10 < size; i10++) {
            fArr[i10] = ((Float) arrayList.get(i10)).floatValue();
        }
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        Parcel parcel = this.f29203b;
        int V0 = za.f.V0(safeParcelableFieldId, parcel);
        parcel.writeFloatArray(fArr);
        za.f.W0(V0, parcel);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void n(FastJsonResponse.Field field, double d7) {
        r(field);
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        Parcel parcel = this.f29203b;
        za.f.U0(parcel, safeParcelableFieldId, 8);
        parcel.writeDouble(d7);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void o(FastJsonResponse.Field field, ArrayList arrayList) {
        r(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        double[] dArr = new double[size];
        for (int i10 = 0; i10 < size; i10++) {
            dArr[i10] = ((Double) arrayList.get(i10)).doubleValue();
        }
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        Parcel parcel = this.f29203b;
        int V0 = za.f.V0(safeParcelableFieldId, parcel);
        parcel.writeDoubleArray(dArr);
        za.f.W0(V0, parcel);
    }

    public final Parcel p() {
        int i10 = this.f29207f;
        Parcel parcel = this.f29203b;
        if (i10 != 0) {
            if (i10 != 1) {
                return parcel;
            }
            za.f.W0(this.f29208g, parcel);
            this.f29207f = 2;
            return parcel;
        }
        int V0 = za.f.V0(20293, parcel);
        this.f29208g = V0;
        za.f.W0(V0, parcel);
        this.f29207f = 2;
        return parcel;
    }

    public final void r(FastJsonResponse.Field field) {
        if (field.f29179g == -1) {
            throw new IllegalStateException("Field does not have a valid safe parcelable field id.");
        }
        Parcel parcel = this.f29203b;
        if (parcel == null) {
            throw new IllegalStateException("Internal Parcel object is null.");
        }
        int i10 = this.f29207f;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("Attempted to parse JSON with a SafeParcelResponse object that is already filled with data.");
            }
        } else {
            this.f29208g = za.f.V0(20293, parcel);
            this.f29207f = 1;
        }
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void setBooleanInternal(FastJsonResponse.Field field, String str, boolean z5) {
        r(field);
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        Parcel parcel = this.f29203b;
        za.f.U0(parcel, safeParcelableFieldId, 4);
        parcel.writeInt(z5 ? 1 : 0);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void setDecodedBytesInternal(FastJsonResponse.Field field, String str, byte[] bArr) {
        r(field);
        za.f.G0(this.f29203b, field.getSafeParcelableFieldId(), bArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void setIntegerInternal(FastJsonResponse.Field field, String str, int i10) {
        r(field);
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        Parcel parcel = this.f29203b;
        za.f.U0(parcel, safeParcelableFieldId, 4);
        parcel.writeInt(i10);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void setLongInternal(FastJsonResponse.Field field, String str, long j10) {
        r(field);
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        Parcel parcel = this.f29203b;
        za.f.U0(parcel, safeParcelableFieldId, 8);
        parcel.writeLong(j10);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void setStringInternal(FastJsonResponse.Field field, String str, String str2) {
        r(field);
        za.f.P0(this.f29203b, field.getSafeParcelableFieldId(), str2, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void setStringMapInternal(FastJsonResponse.Field field, String str, Map map) {
        r(field);
        Bundle bundle = new Bundle();
        for (String str2 : ((Map) Preconditions.checkNotNull(map)).keySet()) {
            bundle.putString(str2, (String) map.get(str2));
        }
        za.f.F0(this.f29203b, field.getSafeParcelableFieldId(), bundle, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void setStringsInternal(FastJsonResponse.Field field, String str, ArrayList arrayList) {
        r(field);
        int size = ((ArrayList) Preconditions.checkNotNull(arrayList)).size();
        String[] strArr = new String[size];
        for (int i10 = 0; i10 < size; i10++) {
            strArr[i10] = (String) arrayList.get(i10);
        }
        za.f.Q0(this.f29203b, field.getSafeParcelableFieldId(), strArr, true);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final String toString() {
        zan zanVar = this.f29205d;
        Preconditions.checkNotNull(zanVar, "Cannot convert to JSON on client side.");
        Parcel p10 = p();
        p10.setDataPosition(0);
        StringBuilder sb2 = new StringBuilder(100);
        s(sb2, (Map) Preconditions.checkNotNull((Map) zanVar.f29216b.get((String) Preconditions.checkNotNull(this.f29206e))), p10);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 1, 4);
        parcel.writeInt(this.f29202a);
        Parcel p10 = p();
        if (p10 != null) {
            int V02 = za.f.V0(2, parcel);
            parcel.appendFrom(p10, 0, p10.dataSize());
            za.f.W0(V02, parcel);
        }
        za.f.O0(parcel, 3, this.f29204c != 0 ? this.f29205d : null, i10);
        za.f.W0(V0, parcel);
    }

    public SafeParcelResponse(SafeParcelable safeParcelable, zan zanVar, String str) {
        this.f29202a = 1;
        Parcel obtain = Parcel.obtain();
        this.f29203b = obtain;
        safeParcelable.writeToParcel(obtain, 0);
        this.f29204c = 1;
        this.f29205d = (zan) Preconditions.checkNotNull(zanVar);
        this.f29206e = (String) Preconditions.checkNotNull(str);
        this.f29207f = 2;
    }

    public SafeParcelResponse(zan zanVar, String str) {
        this.f29202a = 1;
        this.f29203b = Parcel.obtain();
        this.f29204c = 0;
        this.f29205d = (zan) Preconditions.checkNotNull(zanVar);
        this.f29206e = (String) Preconditions.checkNotNull(str);
        this.f29207f = 0;
    }
}
