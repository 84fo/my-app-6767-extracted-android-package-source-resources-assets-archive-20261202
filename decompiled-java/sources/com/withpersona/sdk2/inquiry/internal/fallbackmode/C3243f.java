package com.withpersona.sdk2.inquiry.internal.fallbackmode;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import eu.InterfaceC4681b;
import hn.C6227a0;
import hn.C6249w;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import lu.C7713c;
import lu.C7724n;
import mv.AbstractC8399g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import p427rp.C10788b;
import p427rp.InterfaceC10787a;
import p445sw.C11157x;
import p485up.InquiryAttributes;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.Charsets;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.f */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0017B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J$\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0019\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/f;", "Lrp/a;", "Lhn/w;", "moshi", "Landroid/content/Context;", "context", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i$a;", "staticTemplateSessionFactory", BuildConfig.FLAVOR, "staticTemplateResourceId", "<init>", "(Lhn/w;Landroid/content/Context;Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i$a;I)V", "Lup/e;", "attributes", "Lzt/n;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i;", "b", "(Lup/e;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "sessionToken", "Lmv/g0;", "body", "Lsw/x;", "a", "(Ljava/lang/String;Lmv/g0;Leu/b;)Ljava/lang/Object;", "c", "Lhn/w;", "Landroid/content/Context;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i$a;", "d", "I", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3243f implements InterfaceC10787a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C6249w moshi;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C3246i.a staticTemplateSessionFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int staticTemplateResourceId;

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.f$a */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/f$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "staticTemplateResourceId", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/f;", "a", "(I)Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/f;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        @NotNull
        /* JADX INFO: renamed from: a */
        C3243f mo16997a(int staticTemplateResourceId);
    }

    public C3243f(@NotNull C6249w moshi, @NotNull Context context, @NotNull C3246i.a staticTemplateSessionFactory, int i10) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(staticTemplateSessionFactory, "staticTemplateSessionFactory");
        this.moshi = moshi;
        this.context = context;
        this.staticTemplateSessionFactory = staticTemplateSessionFactory;
        this.staticTemplateResourceId = i10;
    }

    @Override // p427rp.InterfaceC10787a
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo16984a(@NotNull String str, @NotNull AbstractC8399g0 abstractC8399g0, @NotNull InterfaceC4681b<? super C11157x<?>> interfaceC4681b) {
        C11157x c11157xM43921i = C11157x.m43921i(null);
        Intrinsics.checkNotNullExpressionValue(c11157xM43921i, "success(...)");
        return c11157xM43921i;
    }

    @Override // p427rp.InterfaceC10787a
    @Nullable
    /* JADX INFO: renamed from: b */
    public Object mo16985b(@NotNull InquiryAttributes inquiryAttributes, @NotNull InterfaceC4681b<? super C13946n<C3246i>> interfaceC4681b) {
        String string;
        try {
            InputStream inputStreamOpenRawResource = this.context.getResources().openRawResource(this.staticTemplateResourceId);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8), 8192);
            try {
                String strM31891h = C7724n.m31891h(bufferedReader);
                ArrayList arrayList = null;
                C7713c.m31849a(bufferedReader, null);
                JSONArray jSONArrayOptJSONArray = new JSONObject(strM31891h).optJSONArray("steps");
                if (jSONArrayOptJSONArray == null || (string = jSONArrayOptJSONArray.toString()) == null) {
                    C13946n.Companion companion = C13946n.INSTANCE;
                    return C13946n.m52691b(C13947o.m52700a(new C10788b("Failed to open resource as static template")));
                }
                List list = (List) this.moshi.m27072d(C6227a0.m26931j(List.class, NextStep.class)).fromJson(string);
                if (list != null) {
                    List list2 = list;
                    arrayList = new ArrayList(C7222q.m30228u(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add((NextStep) it.next());
                    }
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    C13946n.Companion companion2 = C13946n.INSTANCE;
                    return C13946n.m52691b(C13947o.m52700a(new C10788b("Expected steps to contain at least one step")));
                }
                C13946n.Companion companion3 = C13946n.INSTANCE;
                C3246i.a aVar = this.staticTemplateSessionFactory;
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                return C13946n.m52691b(aVar.mo17010a(arrayList, string2));
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C7713c.m31849a(bufferedReader, th2);
                    throw th3;
                }
            }
        } catch (Exception unused) {
            C13946n.Companion companion4 = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(new C10788b("Failed to open resource as static template. Resource not found.")));
        }
    }

    @Override // p427rp.InterfaceC10787a
    @Nullable
    /* JADX INFO: renamed from: c */
    public Object mo16986c(@NotNull String str, @NotNull AbstractC8399g0 abstractC8399g0, @NotNull InterfaceC4681b<? super C11157x<?>> interfaceC4681b) {
        C11157x c11157xM43921i = C11157x.m43921i(null);
        Intrinsics.checkNotNullExpressionValue(c11157xM43921i, "success(...)");
        return c11157xM43921i;
    }
}
