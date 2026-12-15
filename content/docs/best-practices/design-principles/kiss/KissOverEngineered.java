// Over-engineering: an interface, two plugins, a registry and an engine just to print two lines.
import java.util.ArrayList;
import java.util.List;

public class KissOverEngineered {
    public static void main(String[] args) {
        PluginRegistry registry = new PluginRegistry();
        registry.register(new TitlePlugin());
        registry.register(new TotalPlugin(60));
        System.out.println(new ReportEngine(registry).run());
    }
}

interface ReportPlugin {
    String render();
}

class TitlePlugin implements ReportPlugin {
    public String render() {
        return "Daily report";
    }
}

class TotalPlugin implements ReportPlugin {
    private final int total;

    TotalPlugin(int total) {
        this.total = total;
    }

    public String render() {
        return "Total: " + total;
    }
}

class PluginRegistry {
    private final List<ReportPlugin> plugins = new ArrayList<>();

    void register(ReportPlugin plugin) {
        plugins.add(plugin);
    }

    List<ReportPlugin> all() {
        return plugins;
    }
}

class ReportEngine {
    private final PluginRegistry registry;

    ReportEngine(PluginRegistry registry) {
        this.registry = registry;
    }

    String run() {
        String report = "";
        for (ReportPlugin plugin : registry.all()) {
            report = report + plugin.render() + "\n";
        }
        return report.trim();
    }
}
