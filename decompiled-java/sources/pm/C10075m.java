package pm;

import android.app.Activity;
import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.Task;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p126f9.C4984a;
import p126f9.C4986c;
import p126f9.C4987d;
import p126f9.C4988e;
import p126f9.C4989f;
import p126f9.InterfaceC4985b;
import p457tb.InterfaceC11282f;
import p457tb.InterfaceC11284g;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;

/* JADX INFO: renamed from: pm.m */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00122\u00020\u0001:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ%\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, m29992d2 = {"Lpm/m;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/app/Activity;", "activity", "Lorg/json/JSONObject;", "params", "Lpm/m$a;", "callback", BuildConfig.FLAVOR, "m", "(Landroid/app/Activity;Lorg/json/JSONObject;Lpm/m$a;)V", "y", "t", "Lf9/b;", "x", "(Landroid/app/Activity;)Lf9/b;", "a", "b", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10075m {

    /* JADX INFO: renamed from: pm.m$a */
    @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, m29992d2 = {"Lpm/m$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "jsonResult", "requestType", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;Ljava/lang/String;)V", BuildConfig.FLAVOR, "errorCode", "errorMsg", "b", "(ILjava/lang/String;)V", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo40183a(@NotNull String jsonResult, @Nullable String requestType);

        /* JADX INFO: renamed from: b */
        void mo40184b(int errorCode, @Nullable String errorMsg);
    }

    /* JADX INFO: renamed from: A */
    public static final void m40155A(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: renamed from: B */
    public static final void m40156B(a aVar, Exception e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        Log.e("BlockStoreManager", "Error retrieving from Block Store: ", e10);
        aVar.mo40184b(0, e10.getMessage());
    }

    /* JADX INFO: renamed from: n */
    public static final Unit m40169n(C4989f.a aVar, InterfaceC4985b interfaceC4985b, final a aVar2, Boolean bool) {
        if (bool.booleanValue()) {
            aVar.m23862d(true);
            Log.d("BlockStoreManager", "E2EE is available, enable backing up bytes to the cloud.");
        } else {
            Log.d("BlockStoreManager", "E2EE is not available, only store bytes for D2D restore.");
        }
        C4989f c4989fM23859a = aVar.m23859a();
        Intrinsics.checkNotNullExpressionValue(c4989fM23859a, "build(...)");
        Task<Integer> taskMo6452n = interfaceC4985b.mo6452n(c4989fM23859a);
        final Function1 function1 = new Function1() { // from class: pm.l
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C10075m.m40170o(aVar2, (Integer) obj);
            }
        };
        taskMo6452n.mo12263g(new InterfaceC11284g() { // from class: pm.b
            @Override // p457tb.InterfaceC11284g
            public final void onSuccess(Object obj) {
                C10075m.m40171p(function1, obj);
            }
        }).mo12261e(new InterfaceC11282f() { // from class: pm.c
            @Override // p457tb.InterfaceC11282f
            public final void onFailure(Exception exc) {
                C10075m.m40172q(aVar2, exc);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o */
    public static final Unit m40170o(a aVar, Integer num) {
        aVar.mo40183a(BuildConfig.FLAVOR, "keystore");
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p */
    public static final void m40171p(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: renamed from: q */
    public static final void m40172q(a aVar, Exception e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        Log.e("BlockStoreManager", "Error storing to Block Store: ", e10);
        aVar.mo40184b(0, e10.getMessage());
    }

    /* JADX INFO: renamed from: r */
    public static final void m40173r(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: renamed from: s */
    public static final void m40174s(a aVar, Exception e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        Log.e("BlockStoreManager", "Error retrieving from Block Store: ", e10);
        aVar.mo40184b(0, e10.getMessage());
    }

    /* JADX INFO: renamed from: u */
    public static final Unit m40175u(a aVar, Boolean bool) {
        aVar.mo40183a(BuildConfig.FLAVOR, "keystore");
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: v */
    public static final void m40176v(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: renamed from: w */
    public static final void m40177w(a aVar, Exception e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        Log.e("BlockStoreManager", "Error deleting from Block Store: ", e10);
        aVar.mo40184b(0, e10.getMessage());
    }

    /* JADX INFO: renamed from: z */
    public static final Unit m40178z(String str, a aVar, C4988e c4988e) {
        C4988e.a aVar2 = c4988e.m23854A3().get(str);
        if (aVar2 == null) {
            aVar.mo40184b(6, "No credentials found in Block Store.");
            return Unit.f28062a;
        }
        try {
            byte[] bArrM23855A3 = aVar2.m23855A3();
            Intrinsics.checkNotNullExpressionValue(bArrM23855A3, "getBytes(...)");
            aVar.mo40183a(C7318x.m30618A(bArrM23855A3, 0, 0, true, 3, null), "keystore");
        } catch (Exception unused) {
            aVar.mo40184b(4, "Failed to decode Block Store data.");
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m */
    public final void m40179m(@NotNull Activity activity, @NotNull JSONObject params, @NotNull final a callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            String string = "roblox_credentials";
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("parameters");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("key")) {
                string = jSONObjectOptJSONObject.getString("key");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            String string2 = params.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            byte[] bytes = string2.getBytes(UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            final C4989f.a aVarM23861c = new C4989f.a().m23860b(bytes).m23861c(string);
            Intrinsics.checkNotNull(aVarM23861c);
            final InterfaceC4985b interfaceC4985bM40181x = m40181x(activity);
            Task<Boolean> taskMo6453r = interfaceC4985bM40181x.mo6453r();
            final Function1 function1 = new Function1() { // from class: pm.i
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C10075m.m40169n(aVarM23861c, interfaceC4985bM40181x, callback, (Boolean) obj);
                }
            };
            taskMo6453r.mo12263g(new InterfaceC11284g() { // from class: pm.j
                @Override // p457tb.InterfaceC11284g
                public final void onSuccess(Object obj) {
                    C10075m.m40173r(function1, obj);
                }
            }).mo12261e(new InterfaceC11282f() { // from class: pm.k
                @Override // p457tb.InterfaceC11282f
                public final void onFailure(Exception exc) {
                    C10075m.m40174s(callback, exc);
                }
            });
        } catch (JSONException e10) {
            Log.e("BlockStoreManager", "JSON Exception retrieving key from parameters: ", e10);
            callback.mo40184b(4, e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m40180t(@NotNull Activity activity, @NotNull JSONObject params, @NotNull final a callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            String string = "roblox_credentials";
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("parameters");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("key")) {
                string = jSONObjectOptJSONObject.getString("key");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            C4986c c4986cM23848a = new C4986c.a().m23849b(C7218o.m30201d(string)).m23848a();
            Intrinsics.checkNotNull(c4986cM23848a);
            Task<Boolean> taskMo6451a = m40181x(activity).mo6451a(c4986cM23848a);
            final Function1 function1 = new Function1() { // from class: pm.f
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C10075m.m40175u(callback, (Boolean) obj);
                }
            };
            taskMo6451a.mo12263g(new InterfaceC11284g() { // from class: pm.g
                @Override // p457tb.InterfaceC11284g
                public final void onSuccess(Object obj) {
                    C10075m.m40176v(function1, obj);
                }
            }).mo12261e(new InterfaceC11282f() { // from class: pm.h
                @Override // p457tb.InterfaceC11282f
                public final void onFailure(Exception exc) {
                    C10075m.m40177w(callback, exc);
                }
            });
        } catch (JSONException e10) {
            Log.e("BlockStoreManager", "JSON Exception retrieving key from parameters: ", e10);
            callback.mo40184b(4, e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: x */
    public final InterfaceC4985b m40181x(Activity activity) {
        InterfaceC4985b interfaceC4985bM23845a = C4984a.m23845a(activity);
        Intrinsics.checkNotNullExpressionValue(interfaceC4985bM23845a, "getClient(...)");
        return interfaceC4985bM23845a;
    }

    /* JADX INFO: renamed from: y */
    public final void m40182y(@NotNull Activity activity, @NotNull JSONObject params, @NotNull final a callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("parameters");
            String string = (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has("key")) ? "roblox_credentials" : jSONObjectOptJSONObject.getString("key");
            Pair pair = new Pair(string, new C4987d.a().m23853b(C7218o.m30201d(string)).m23852a());
            final String str = (String) pair.m29998a();
            Object objM29999b = pair.m29999b();
            Intrinsics.checkNotNullExpressionValue(objM29999b, "component2(...)");
            Task<C4988e> taskMo6454t = m40181x(activity).mo6454t((C4987d) objM29999b);
            final Function1 function1 = new Function1() { // from class: pm.a
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C10075m.m40178z(str, callback, (C4988e) obj);
                }
            };
            taskMo6454t.mo12263g(new InterfaceC11284g() { // from class: pm.d
                @Override // p457tb.InterfaceC11284g
                public final void onSuccess(Object obj) {
                    C10075m.m40155A(function1, obj);
                }
            }).mo12261e(new InterfaceC11282f() { // from class: pm.e
                @Override // p457tb.InterfaceC11282f
                public final void onFailure(Exception exc) {
                    C10075m.m40156B(callback, exc);
                }
            });
        } catch (JSONException e10) {
            Log.e("BlockStoreManager", "JSON Exception retrieving key from parameters: ", e10);
            callback.mo40184b(4, e10.getMessage());
        }
    }
}
