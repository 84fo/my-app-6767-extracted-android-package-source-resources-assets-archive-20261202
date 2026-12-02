package p274lj;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.roblox.client.provider.ShellConfigurationContentProvider;
import p248kj.C7171a;
import ph.EnumC10048a;

/* JADX INFO: renamed from: lj.e */
/* JADX INFO: loaded from: classes2.dex */
public class C7590e extends AbstractC7586a {

    /* JADX INFO: renamed from: a */
    public final ShellConfigurationContentProvider f29003a;

    /* JADX INFO: renamed from: b */
    public Context f29004b;

    /* JADX INFO: renamed from: lj.e$a */
    public class a extends C7171a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f29005a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f29006b;

        public a(String str, String str2) {
            this.f29005a = str;
            this.f29006b = str2;
        }

        @Override // p248kj.C7171a, android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[]{"dev_branch", "dev_commit"};
        }

        @Override // p248kj.C7171a, android.database.AbstractCursor, android.database.Cursor
        public String getString(int i10) {
            if (i10 == getColumnIndex("dev_branch")) {
                return this.f29005a;
            }
            if (i10 == getColumnIndex("dev_commit")) {
                return this.f29006b;
            }
            return null;
        }
    }

    public C7590e(ShellConfigurationContentProvider shellConfigurationContentProvider, Context context) {
        this.f29003a = shellConfigurationContentProvider;
        this.f29004b = context;
    }

    @Override // p274lj.InterfaceC7594i
    /* JADX INFO: renamed from: a */
    public Cursor mo31476a(Uri uri) {
        return new a(this.f29003a.m15709d().m40121e(), this.f29003a.m15709d().m40122f());
    }

    @Override // p274lj.InterfaceC7594i
    /* JADX INFO: renamed from: b */
    public EnumC10048a mo31477b(InterfaceC7594i.a aVar) {
        if (aVar == InterfaceC7594i.a.GET) {
            return EnumC10048a.GetDevBranchAndCommit;
        }
        return null;
    }
}
