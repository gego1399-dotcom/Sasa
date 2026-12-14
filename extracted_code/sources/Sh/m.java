package Sh;

import P4.y;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.flutter.plugin.common.MethodCall;
import java.nio.ByteBuffer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes.dex */
public final class m implements o {

    /* renamed from: a, reason: collision with root package name */
    public static final m f15102a = new m();

    @Override // Sh.o
    public MethodCall a(ByteBuffer byteBuffer) {
        Object nextValue;
        Object obj = null;
        try {
            if (byteBuffer == null) {
                nextValue = null;
            } else {
                try {
                    v.f15106b.getClass();
                    JSONTokener jSONTokener = new JSONTokener(v.a(byteBuffer));
                    nextValue = jSONTokener.nextValue();
                    if (jSONTokener.more()) {
                        throw new IllegalArgumentException("Invalid JSON");
                    }
                } catch (JSONException e10) {
                    throw new IllegalArgumentException("Invalid JSON", e10);
                }
            }
            if (nextValue instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) nextValue;
                Object obj2 = jSONObject.get("method");
                Object opt = jSONObject.opt("args");
                if (opt != JSONObject.NULL) {
                    obj = opt;
                }
                if (obj2 instanceof String) {
                    return new MethodCall(obj, (String) obj2);
                }
            }
            throw new IllegalArgumentException("Invalid method call: " + nextValue);
        } catch (JSONException e11) {
            throw new IllegalArgumentException("Invalid JSON", e11);
        }
    }

    @Override // Sh.o
    public ByteBuffer b(Object obj) {
        JSONArray put = new JSONArray().put(y.L0(obj));
        if (put == null) {
            return null;
        }
        Object L02 = y.L0(put);
        if (L02 instanceof String) {
            v vVar = v.f15106b;
            String quote = JSONObject.quote((String) L02);
            vVar.getClass();
            return v.b(quote);
        }
        v vVar2 = v.f15106b;
        String obj2 = L02.toString();
        vVar2.getClass();
        return v.b(obj2);
    }

    @Override // Sh.o
    public Object c(ByteBuffer byteBuffer) {
        try {
            try {
                v.f15106b.getClass();
                JSONTokener jSONTokener = new JSONTokener(v.a(byteBuffer));
                Object nextValue = jSONTokener.nextValue();
                if (jSONTokener.more()) {
                    throw new IllegalArgumentException("Invalid JSON");
                }
                if (nextValue instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) nextValue;
                    Object obj = null;
                    if (jSONArray.length() == 1) {
                        Object opt = jSONArray.opt(0);
                        if (opt == JSONObject.NULL) {
                            return null;
                        }
                        return opt;
                    }
                    if (jSONArray.length() == 3) {
                        Object obj2 = jSONArray.get(0);
                        Object opt2 = jSONArray.opt(1);
                        Object obj3 = JSONObject.NULL;
                        if (opt2 == obj3) {
                            opt2 = null;
                        }
                        Object opt3 = jSONArray.opt(2);
                        if (opt3 != obj3) {
                            obj = opt3;
                        }
                        if ((obj2 instanceof String) && (opt2 == null || (opt2 instanceof String))) {
                            throw new k((String) obj2, (String) opt2, obj);
                        }
                    }
                }
                throw new IllegalArgumentException("Invalid envelope: " + nextValue);
            } catch (JSONException e10) {
                throw new IllegalArgumentException("Invalid JSON", e10);
            }
        } catch (JSONException e11) {
            throw new IllegalArgumentException("Invalid JSON", e11);
        }
    }

    @Override // Sh.o
    public ByteBuffer d(MethodCall methodCall) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", methodCall.f47337a);
            jSONObject.put("args", y.L0(methodCall.f47338b));
            Object L02 = y.L0(jSONObject);
            if (L02 instanceof String) {
                v vVar = v.f15106b;
                String quote = JSONObject.quote((String) L02);
                vVar.getClass();
                return v.b(quote);
            }
            v vVar2 = v.f15106b;
            String obj = L02.toString();
            vVar2.getClass();
            return v.b(obj);
        } catch (JSONException e10) {
            throw new IllegalArgumentException("Invalid JSON", e10);
        }
    }

    @Override // Sh.o
    public ByteBuffer e(String str, String str2) {
        JSONArray put = new JSONArray().put(UiComponentContainer.RESULT_ERROR).put(y.L0(str)).put(JSONObject.NULL).put(y.L0(str2));
        if (put == null) {
            return null;
        }
        Object L02 = y.L0(put);
        if (L02 instanceof String) {
            v vVar = v.f15106b;
            String quote = JSONObject.quote((String) L02);
            vVar.getClass();
            return v.b(quote);
        }
        v vVar2 = v.f15106b;
        String obj = L02.toString();
        vVar2.getClass();
        return v.b(obj);
    }

    @Override // Sh.o
    public ByteBuffer f(String str, String str2, Object obj) {
        JSONArray put = new JSONArray().put(str).put(y.L0(str2)).put(y.L0(obj));
        if (put == null) {
            return null;
        }
        Object L02 = y.L0(put);
        if (L02 instanceof String) {
            v vVar = v.f15106b;
            String quote = JSONObject.quote((String) L02);
            vVar.getClass();
            return v.b(quote);
        }
        v vVar2 = v.f15106b;
        String obj2 = L02.toString();
        vVar2.getClass();
        return v.b(obj2);
    }
}
