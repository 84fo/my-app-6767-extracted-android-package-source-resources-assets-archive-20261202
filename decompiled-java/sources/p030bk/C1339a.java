package p030bk;

import android.os.AsyncTask;
import androidx.annotation.NonNull;
import com.roblox.client.routing.model.RouteModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import mw.C8426c;
import p272lg.C7563u;
import p340ok.C9718n;
import p340ok.C9721q;
import p593yh.C13268g;

/* JADX INFO: renamed from: bk.a */
/* JADX INFO: loaded from: classes2.dex */
public class C1339a {

    /* JADX INFO: renamed from: a */
    public C8426c f5728a;

    /* JADX INFO: renamed from: b */
    public C1340b f5729b;

    /* JADX INFO: renamed from: c */
    public Executor f5730c;

    /* JADX INFO: renamed from: bk.a$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5731a;

        static {
            int[] iArr = new int[EnumC1341c.values().length];
            f5731a = iArr;
            try {
                iArr[EnumC1341c.PROFILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5731a[EnumC1341c.GAME_DETAILS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: bk.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final C1339a f5732a = new C1339a(C8426c.m34652d(), new C1340b(), AsyncTask.THREAD_POOL_EXECUTOR);
    }

    /* JADX INFO: renamed from: bk.a$c */
    public static class c extends AsyncTask<String, Void, List<C1342d>> {

        /* JADX INFO: renamed from: a */
        public C8426c f5733a;

        /* JADX INFO: renamed from: b */
        public C1340b f5734b;

        /* JADX INFO: renamed from: c */
        public Executor f5735c;

        /* JADX INFO: renamed from: d */
        public String f5736d;

        /* JADX INFO: renamed from: e */
        public String f5737e;

        /* JADX INFO: renamed from: bk.a$c$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ List f5738a;

            public a(List list) {
                this.f5738a = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                String strM50696c;
                for (C1342d c1342d : this.f5738a) {
                    C9721q.m38948h("AppRouter", "Trying to post event: " + c1342d.m7472a().m7469b());
                    C13268g c13268gM50695b = C13268g.m50695b(c1342d.m7472a().m7469b());
                    int i10 = a.f5731a[c1342d.m7472a().ordinal()];
                    if (i10 == 1) {
                        String str = c1342d.m7472a().m7471d()[0];
                        if (!c1342d.m7473b().containsKey(str)) {
                            c.this.f5734b.m7460c(c1342d.m7472a().m7469b(), c.this.f5736d);
                            return;
                        } else {
                            try {
                                strM50696c = C13268g.m50696c(Long.valueOf(c1342d.m7473b().get(str)).longValue());
                            } catch (NumberFormatException unused) {
                                c.this.f5734b.m7461d(c1342d.m7472a().m7469b(), c.this.f5736d);
                                return;
                            }
                        }
                    } else if (i10 != 2) {
                        strM50696c = null;
                    } else {
                        String str2 = c1342d.m7472a().m7471d()[0];
                        if (!c1342d.m7473b().containsKey(str2)) {
                            c.this.f5734b.m7460c(c1342d.m7472a().m7469b(), c.this.f5736d);
                            return;
                        } else {
                            try {
                                strM50696c = String.valueOf(Long.valueOf(c1342d.m7473b().get(str2)).longValue());
                            } catch (NumberFormatException unused2) {
                                c.this.f5734b.m7461d(c1342d.m7472a().m7469b(), c.this.f5736d);
                                return;
                            }
                        }
                    }
                    if (strM50696c != null) {
                        c13268gM50695b.m50702i(strM50696c);
                        c.this.f5734b.m7466i();
                    } else {
                        c.this.f5734b.m7467j();
                    }
                    c.this.f5733a.m34659j(c13268gM50695b);
                }
            }
        }

        public c(C8426c c8426c, C1340b c1340b, Executor executor) {
            this.f5733a = c8426c;
            this.f5734b = c1340b;
            this.f5735c = executor;
        }

        /* JADX INFO: renamed from: d */
        public final List<C1342d> m7447d(List<String> list, HashMap<String, String> map) {
            C1342d c1342d;
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < list.size(); i10++) {
                try {
                    EnumC1341c enumC1341cValueOf = EnumC1341c.valueOf(list.get(i10).toUpperCase());
                    if (i10 != list.size() - 1) {
                        c1342d = new C1342d(enumC1341cValueOf);
                    } else {
                        if (enumC1341cValueOf.m7470c() != map.size()) {
                            C9721q.m38948h("AppRouter", "Incorrect number of parameters. Stop building routes.");
                            this.f5734b.m7463f(enumC1341cValueOf.m7469b(), this.f5736d);
                            return arrayList;
                        }
                        c1342d = new C1342d(enumC1341cValueOf, map);
                    }
                    arrayList.add(c1342d);
                } catch (IllegalArgumentException unused) {
                    C9721q.m38948h("AppRouter", "AppTarget not recognized. Stop building routes.");
                }
            }
            return arrayList;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public List<C1342d> doInBackground(String... strArr) {
            this.f5734b.m7465h();
            RouteModel routeModelM7452i = m7452i(strArr[0]);
            if (routeModelM7452i == null) {
                return Collections.EMPTY_LIST;
            }
            C9721q.m38942b("AppRouter", "defaultActionHandler: " + routeModelM7452i.default_action_handler + ". action: " + routeModelM7452i.default_action);
            if (!m7457n(routeModelM7452i)) {
                this.f5734b.m7458a();
                C9721q.m38942b("AppRouter", "Should be handled by Lua.");
                return Collections.EMPTY_LIST;
            }
            this.f5734b.m7459b();
            String str = routeModelM7452i.default_action;
            this.f5736d = str;
            List<C1342d> listM7453j = m7453j(str);
            if (listM7453j.size() == 0) {
                this.f5734b.m7464g(this.f5736d);
            }
            return listM7453j;
        }

        /* JADX INFO: renamed from: f */
        public final String m7449f(String str) {
            int iIndexOf = str.indexOf(47);
            if (iIndexOf == -1) {
                return null;
            }
            return str.substring(0, iIndexOf);
        }

        /* JADX INFO: renamed from: g */
        public final List<String> m7450g(String str) {
            ArrayList arrayList = new ArrayList(Arrays.asList(str.split("/")));
            if (arrayList.size() != 0) {
                arrayList.remove(0);
                if (arrayList.size() != 0) {
                    String[] strArrSplit = ((String) arrayList.get(arrayList.size() - 1)).split("\\?");
                    if (strArrSplit.length != 0) {
                        arrayList.remove(arrayList.size() - 1);
                        arrayList.add(strArrSplit[0]);
                        return arrayList;
                    }
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: h */
        public HashMap<String, String> m7451h(String str) {
            String str2;
            String[] strArrSplit = str.split("\\?");
            HashMap<String, String> map = new HashMap<>();
            if (strArrSplit.length >= 2 && (str2 = strArrSplit[1]) != null) {
                for (String str3 : str2.split("&")) {
                    if (str3 != null) {
                        String[] strArrSplit2 = str3.split("=");
                        if (strArrSplit2.length == 2) {
                            map.put(strArrSplit2[0], strArrSplit2[1]);
                        }
                    }
                }
            }
            return map;
        }

        /* JADX INFO: renamed from: i */
        public final RouteModel m7452i(String str) {
            try {
                return (RouteModel) C9718n.m38936a(str, RouteModel.class);
            } catch (C7563u unused) {
                C9721q.m38948h("AppRouter", "Invalid json string.");
                this.f5734b.m7462e(str);
                return null;
            }
        }

        /* JADX INFO: renamed from: j */
        public final List<C1342d> m7453j(String str) {
            ArrayList arrayList = new ArrayList();
            String strM7456m = m7456m(str);
            C9721q.m38942b("AppRouter", "Path: " + strM7456m);
            if (strM7456m != null) {
                this.f5737e = m7449f(strM7456m);
                C9721q.m38942b("AppRouter", "ActionType: " + this.f5737e);
                List<String> listM7450g = m7450g(strM7456m);
                C9721q.m38942b("AppRouter", "Actions: " + listM7450g);
                if (listM7450g.size() != 0) {
                    return m7447d(listM7450g, m7451h(strM7456m));
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: k */
        public final void m7454k(List<C1342d> list) {
            this.f5735c.execute(new a(list));
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(List<C1342d> list) {
            super.onPostExecute(list);
            m7454k(list);
        }

        /* JADX INFO: renamed from: m */
        public final String m7456m(String str) {
            int iIndexOf = str.indexOf("://");
            if (iIndexOf == -1) {
                return null;
            }
            return str.substring(iIndexOf + 3);
        }

        /* JADX INFO: renamed from: n */
        public final boolean m7457n(@NonNull RouteModel routeModel) {
            String str = routeModel.android_default_action_handler;
            return str != null ? "native".equals(str) : "native".equals(routeModel.default_action_handler);
        }
    }

    public C1339a(C8426c c8426c, C1340b c1340b, Executor executor) {
        this.f5728a = c8426c;
        this.f5729b = c1340b;
        this.f5730c = executor;
    }

    /* JADX INFO: renamed from: a */
    public static C1339a m7441a() {
        return b.f5732a;
    }

    /* JADX INFO: renamed from: b */
    public void m7442b(String str) {
        new c(this.f5728a, this.f5729b, this.f5730c).executeOnExecutor(this.f5730c, str);
    }
}
