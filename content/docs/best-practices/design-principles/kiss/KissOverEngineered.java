// Over-engineering: a plugin framework for a report that ships with the application.
import java.util.ArrayList;
import java.util.List;

public class KissOverEngineered {
    public static void main(String[] args) {
        PluginRegistry registry = new PluginRegistry();
        registry.register(new TitlePlugin());
        registry.register(new TotalPlugin(List.of(10, 20, 30)));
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
    private final List<Integer> values;

    TotalPlugin(List<Integer> values) {
        this.values = values;
    }

    public String render() {
        return "Total: " + values.stream().mapToInt(Integer::intValue).sum();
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
        StringBuilder out = new StringBuilder();
        for (ReportPlugin plugin : registry.all()) {
            out.append(plugin.render()).append('\n');
        }
        return out.toString().trim();
    }
}
