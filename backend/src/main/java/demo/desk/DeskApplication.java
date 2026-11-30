package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Canal garden north bay","Canal stewards","Community garden","Requested","BAY-17",LocalDate.now().plusDays(2),"Wait for the adjoining bay to free two places.",9,6));
  repo.insert("2",new DeskRecord.Input("Library courtyard intake","Library residents","Shared courtyard","Space check","BAY-18",LocalDate.now().plusDays(6),"Ask the courtyard steward which bay will be available.",8,7));
  repo.insert("3",new DeskRecord.Input("Meadow allotment crates","Meadow volunteers","Public allotment","Agreed","BAY-19",LocalDate.now().plusDays(10),"The allotment team set aside six places and confirmed the bay.",5,7));
  repo.insert("4",new DeskRecord.Input("Orchard garden reserve","Orchard stewards","Community garden","Requested","BAY-21",LocalDate.now().plusDays(14),"Check the north bay sheet before moving the crates.",7,5));
  repo.insert("5",new DeskRecord.Input("Cedar courtyard move","Cedar site lead","Shared courtyard","Space check","BAY-22",LocalDate.now().plusDays(18),"The receiving steward reports fewer places than requested.",6,4));
  repo.insert("6",new DeskRecord.Input("West allotment closing bay","West allotment team","Public allotment","Agreed","BAY-23",LocalDate.now().plusDays(22),"The steward confirmed the empty places and marked the bay.",3,5));
  }};
 }
}
