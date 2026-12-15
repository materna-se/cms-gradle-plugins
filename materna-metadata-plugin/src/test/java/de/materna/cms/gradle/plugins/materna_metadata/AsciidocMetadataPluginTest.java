/*
 * Copyright 2025 Materna Information & Communications SE
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package de.materna.cms.gradle.plugins.materna_metadata;

import org.asciidoctor.gradle.jvm.AsciidoctorJExtension;
import org.asciidoctor.gradle.model5.core.AsciidoctorModelExtension;
import org.asciidoctor.gradle.model5.core.attributes.Attributes;
import org.gradle.api.Project;
import org.gradle.testfixtures.ProjectBuilder;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AsciidocMetadataPluginTest {

    @Test
    void testAsciidocPlugin() {

        Project project = ProjectBuilder.builder().build();

        project.getPlugins().apply("org.asciidoctor.jvm.convert");
        project.getPlugins().apply(MaternaMetadataPlugin.class);

        AsciidoctorJExtension asciidoctorJExtension = project.getExtensions().findByType(AsciidoctorJExtension.class);

        assertThat(asciidoctorJExtension).isNotNull();

        assertThat(asciidoctorJExtension.getAttributes()).containsKeys("author", "orgname", "copyright");

    }

    @Test
    void testAsciidocPdfPlugin() {

        Project project = ProjectBuilder.builder().build();

        project.getPlugins().apply("org.asciidoctor.jvm.pdf");
        project.getPlugins().apply(MaternaMetadataPlugin.class);

        AsciidoctorModelExtension asciidoctorModelExtension = project.getExtensions().findByType(AsciidoctorModelExtension.class);

        assertThat(asciidoctorModelExtension).isNotNull();

        Attributes mainAttributes = asciidoctorModelExtension.getPublications().getByName("main").getSourceSet().getAttributes();

        assertThat(mainAttributes.getAttributeResolver().get()).containsKeys("author", "orgname", "copyright");

    }

    @Test
    void testAsciidoc5Plugin() {
        Project project = ProjectBuilder.builder().build();

        project.getPlugins().apply("org.asciidoctor.jvm");
        project.getPlugins().apply(MaternaMetadataPlugin.class);

        AsciidoctorModelExtension asciidoctorModelExtension = project.getExtensions().findByType(AsciidoctorModelExtension.class);

        assertThat(asciidoctorModelExtension).isNotNull();

        Attributes mainAttributes = asciidoctorModelExtension.getPublications().getByName("main").getSourceSet().getAttributes();

        assertThat(mainAttributes.getAttributeResolver().get()).containsKeys("author", "orgname", "copyright");
    }

}