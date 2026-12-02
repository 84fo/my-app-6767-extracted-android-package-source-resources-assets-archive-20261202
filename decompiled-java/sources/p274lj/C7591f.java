package p274lj;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import bh.C1311u;
import p248kj.C7171a;
import ph.EnumC10048a;

/* JADX INFO: renamed from: lj.f */
/* JADX INFO: loaded from: classes2.dex */
public class C7591f extends AbstractC7586a {

    /* JADX INFO: renamed from: a */
    public Context f29008a;

    /* JADX INFO: renamed from: lj.f$a */
    public class a extends C7171a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f29009a;

        public a(String str) {
            this.f29009a = str;
        }

        @Override // p248kj.C7171a, android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[]{"dev_rpc_ip_port_override"};
        }

        @Override // p248kj.C7171a, android.database.AbstractCursor, android.database.Cursor
        public String getString(int i10) {
            return this.f29009a;
        }
    }

    public C7591f(Context context) {
        this.f29008a = context;
    }

    @Override // p274lj.InterfaceC7594i
    /* JADX INFO: renamed from: a */
    public Cursor mo31476a(Uri uri) {
        return new a(C1311u.m6883b(this.f29008a));
    }

    @Override // p274lj.InterfaceC7594i
    /* JADX INFO: renamed from: b */
    public EnumC10048a mo31477b(InterfaceC7594i.a aVar) {
        if (aVar == InterfaceC7594i.a.GET) {
            return EnumC10048a.GetDevRpcIpAndPort;
        }
        return null;
    }
}
