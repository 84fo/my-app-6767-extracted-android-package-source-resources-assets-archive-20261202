package com.roblox.client.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import bh.C1250b1;
import bh.C1303r0;
import bi.C1334f;
import java.util.Objects;
import p200ik.C6609x;
import p248kj.C7173c;
import p274lj.C7589d;
import p274lj.C7590e;
import p274lj.C7591f;
import p274lj.C7592g;
import p274lj.C7593h;
import p274lj.C7595j;
import p274lj.InterfaceC7594i;
import p340ok.C9721q;
import p532wh.C12588b;
import ph.C10050c;
import ph.EnumC10048a;

/* JADX INFO: loaded from: classes2.dex */
public class ShellConfigurationContentProvider extends ContentProvider {

    /* JADX INFO: renamed from: b */
    public UriMatcher f11922b;

    /* JADX INFO: renamed from: d */
    public C10050c f11924d;

    /* JADX INFO: renamed from: e */
    public C10050c.a f11925e;

    /* JADX INFO: renamed from: a */
    public final String f11921a = "rbx.config";

    /* JADX INFO: renamed from: c */
    public SparseArray<InterfaceC7594i> f11923c = new SparseArray<>();

    /* JADX INFO: renamed from: a */
    public final boolean m15706a() {
        if (C12588b.m48187a()) {
            return true;
        }
        String callingPackage = getCallingPackage();
        if (callingPackage != null) {
            return callingPackage.startsWith("com.roblox.client") || callingPackage.startsWith("com.tencent.roblox");
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public String m15707b(Context context) {
        return context.getPackageName() + context.getString(C1303r0.f5414O1);
    }

    /* JADX INFO: renamed from: c */
    public C10050c.a m15708c() {
        return this.f11925e;
    }

    /* JADX INFO: renamed from: d */
    public C10050c m15709d() {
        return this.f11924d;
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, String str, String[] strArr) {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m15710e(String str, InterfaceC7594i interfaceC7594i) {
        m15711f(str, interfaceC7594i, interfaceC7594i.mo31477b(InterfaceC7594i.a.GET));
        m15711f(str, interfaceC7594i, interfaceC7594i.mo31477b(InterfaceC7594i.a.POST));
    }

    /* JADX INFO: renamed from: f */
    public final void m15711f(String str, InterfaceC7594i interfaceC7594i, EnumC10048a enumC10048a) {
        if (enumC10048a != null) {
            this.f11922b.addURI(str, enumC10048a.f37797a, enumC10048a.f37798b);
            this.f11923c.put(enumC10048a.f37798b, interfaceC7594i);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m15712g() {
        this.f11922b = new UriMatcher(-1);
        String strM15707b = m15707b(getContext());
        m15710e(strM15707b, new C7592g());
        m15710e(strM15707b, new C7589d(this, getContext()));
        m15710e(strM15707b, new C7595j(getContext()));
        m15710e(strM15707b, new C7591f(getContext()));
        m15710e(strM15707b, new C7590e(this, getContext()));
        m15710e(strM15707b, new C7593h());
    }

    @Override // android.content.ContentProvider
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(@NonNull Uri uri, ContentValues contentValues) {
        if (!m15706a()) {
            return null;
        }
        C9721q.m38948h("rbx.config", "insert() called with uri: " + uri);
        InterfaceC7594i interfaceC7594i = this.f11923c.get(this.f11922b.match(uri));
        if (interfaceC7594i != null) {
            interfaceC7594i.mo31473c(uri, contentValues);
            return uri;
        }
        C9721q.m38951k("rbx.config", "No handler found for insert");
        return uri;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        Objects.requireNonNull(context);
        Context applicationContext = context.getApplicationContext();
        C7173c c7173c = new C7173c(context);
        this.f11925e = c7173c;
        C10050c c10050c = c7173c.read();
        this.f11924d = c10050c;
        C1250b1.m6742L0(c10050c);
        C6609x.m28003m().m28009F(applicationContext);
        C1334f.f5715a.m7060p(C1250b1.m6759U(applicationContext));
        C6609x.m28003m().m28008E();
        m15712g();
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(@NonNull Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (!m15706a()) {
            return null;
        }
        C9721q.m38948h("rbx.config", "query() called with uri: " + uri);
        InterfaceC7594i interfaceC7594i = this.f11923c.get(this.f11922b.match(uri));
        if (interfaceC7594i != null) {
            return interfaceC7594i.mo31476a(uri);
        }
        C9721q.m38951k("rbx.config", "No handler found for query");
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
