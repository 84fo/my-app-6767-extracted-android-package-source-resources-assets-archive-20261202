package p093e3;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p208j3.C6725b;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e3.t */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ'\u0010\u0014\u001a\u0004\u0018\u00010\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR*\u0010!\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00078G@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R.\u0010&\u001a\u0004\u0018\u00010\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\t8G@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\"\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010%R.\u0010*\u001a\u0004\u0018\u00010\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\t8G@GX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010\u000f\"\u0004\b)\u0010%¨\u0006+"}, m29992d2 = {"Le3/t;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "request", BuildConfig.FLAVOR, "shouldFallbackToPreU", "Le3/s;", "b", "(Ljava/lang/Object;Z)Le3/s;", "c", "(Z)Le3/s;", "f", "()Le3/s;", "g", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "classNames", "e", "(Ljava/util/List;Landroid/content/Context;)Le3/s;", "a", "(Landroid/content/Context;)Ljava/util/List;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "value", "Z", "getTestMode", "()Z", "setTestMode", "(Z)V", "testMode", "Le3/s;", "getTestPostUProvider", "setTestPostUProvider", "(Le3/s;)V", "testPostUProvider", "d", "getTestPreUProvider", "setTestPreUProvider", "testPreUProvider", "credentials_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C4049t {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean testMode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public InterfaceC4047s testPostUProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public InterfaceC4047s testPreUProvider;

    public C4049t(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceC4047s m20367d(C4049t c4049t, Object obj, boolean z10, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return c4049t.m20369b(obj, z10);
    }

    /* JADX INFO: renamed from: a */
    public final List<String> m20368a(Context context) throws PackageManager.NameNotFoundException {
        String string;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 132);
        ArrayList arrayList = new ArrayList();
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            Intrinsics.checkNotNull(serviceInfoArr);
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                Bundle bundle = serviceInfo.metaData;
                if (bundle != null && (string = bundle.getString("androidx.credentials.CREDENTIAL_PROVIDER_KEY")) != null) {
                    arrayList.add(string);
                }
            }
        }
        return CollectionsKt.m30014M0(arrayList);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final InterfaceC4047s m20369b(@NotNull Object request, boolean shouldFallbackToPreU) {
        Intrinsics.checkNotNullParameter(request, "request");
        if ((request instanceof C4031k) || Intrinsics.m30301c(request, "androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return m20372f();
        }
        if (request instanceof C4032k0) {
            for (AbstractC4045r abstractC4045r : ((C4032k0) request).m20327a()) {
                if ((abstractC4045r instanceof C4044q0) || (abstractC4045r instanceof C4038n0)) {
                    return m20372f();
                }
            }
        } else {
            if ((request instanceof AbstractC4056w0) || ((request instanceof C4027i) && ((C4027i) request).getIsConditional())) {
                return m20372f();
            }
            if (request instanceof C4019e) {
                return m20372f();
            }
        }
        return m20370c(shouldFallbackToPreU);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final InterfaceC4047s m20370c(boolean shouldFallbackToPreU) {
        if (C6725b.m28561b(this.context) || C6725b.m28560a(this.context)) {
            return m20372f();
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            InterfaceC4047s interfaceC4047sM20373g = m20373g();
            return (interfaceC4047sM20373g == null && shouldFallbackToPreU) ? m20372f() : interfaceC4047sM20373g;
        }
        if (i10 <= 33) {
            return m20372f();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC4047s m20371e(List<String> classNames, Context context) {
        Iterator<String> it = classNames.iterator();
        InterfaceC4047s interfaceC4047s = null;
        while (it.hasNext()) {
            try {
                Object objNewInstance = Class.forName(it.next()).getConstructor(Context.class).newInstance(context);
                Intrinsics.m30302d(objNewInstance, "null cannot be cast to non-null type androidx.credentials.CredentialProvider");
                InterfaceC4047s interfaceC4047s2 = (InterfaceC4047s) objNewInstance;
                if (!interfaceC4047s2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (interfaceC4047s != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    interfaceC4047s = interfaceC4047s2;
                }
            } catch (Throwable unused) {
            }
        }
        return interfaceC4047s;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC4047s m20372f() throws PackageManager.NameNotFoundException {
        if (!this.testMode) {
            List<String> listM20368a = m20368a(this.context);
            if (listM20368a.isEmpty()) {
                return null;
            }
            return m20371e(listM20368a, this.context);
        }
        InterfaceC4047s interfaceC4047s = this.testPreUProvider;
        if (interfaceC4047s == null) {
            return null;
        }
        Intrinsics.checkNotNull(interfaceC4047s);
        if (interfaceC4047s.isAvailableOnDevice()) {
            return this.testPreUProvider;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC4047s m20373g() {
        if (!this.testMode) {
            C4018d0 c4018d0 = new C4018d0(this.context);
            if (c4018d0.isAvailableOnDevice()) {
                return c4018d0;
            }
            return null;
        }
        InterfaceC4047s interfaceC4047s = this.testPostUProvider;
        if (interfaceC4047s == null) {
            return null;
        }
        Intrinsics.checkNotNull(interfaceC4047s);
        if (interfaceC4047s.isAvailableOnDevice()) {
            return this.testPostUProvider;
        }
        return null;
    }
}
