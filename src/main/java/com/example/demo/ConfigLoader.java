package com.example.demo;

import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.Representer;
import org.yaml.snakeyaml.LoaderOptions;

public class ConfigLoader {

    public AppConfig load(String text) {
        Yaml yaml = new Yaml(new Constructor(AppConfig.class, new LoaderOptions()));
        return yaml.load(text);
    }

    public String dump(AppConfig config) {
        Representer representer = new Representer(new DumperOptions());
        representer.addClassTag(AppConfig.class, Tag.MAP);
        DumperOptions options = new DumperOptions();
        options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        return new Yaml(representer, options).dump(config);
    }
}
