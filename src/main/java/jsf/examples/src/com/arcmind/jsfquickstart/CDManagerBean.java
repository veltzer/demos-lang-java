package jsf.examples.src.com.arcmind.jsfquickstart;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.faces.model.DataModel;
import jakarta.faces.model.ListDataModel;

@Named("CDManagerBean")
@SessionScoped
public class CDManagerBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private String title;
	private Float price;
	private String artist;
	private boolean editMode = false;
	private int rowIndex = -1;

	private ArrayList<CD> cds = new ArrayList<>();
	/**
	 * The table's model over cds. A DataModel is not serializable, so a
	 * session restored from disk builds it again on first use.
	 */
	private transient DataModel<CD> cdModel;

	/**
	 * @return Returns the artist.
	 */
	public String getArtist() {
		return artist;
	}

	/**
	 * @param artist The artist to set.
	 */
	public void setArtist(String iartist) {
		artist = iartist;
	}

	/**
	 * @return Returns the cds.
	 */
	public DataModel<CD> getCds() {
		if (cdModel == null) {
			cdModel = new ListDataModel<>(cds);
		}
		return cdModel;
	}

	/**
	 * @param cds The cds to set.
	 */
	public void setCds(List<CD> icds) {
		cds = new ArrayList<>(icds);
		cdModel = null;
	}

	/**
	 * @return Returns the price.
	 */
	public Float getPrice() {
		return price;
	}

	/**
	 * @param price The price to set.
	 */
	public void setPrice(Float iprice) {
		price = iprice;
	}

	/**
	 * @return Returns the title.
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * @param title The title to set.
	 */
	public void setTitle(String ititle) {
		title = ititle;
	}

	public String addCD() {
		cds.add(new CD(title, artist, price));
		return "success";
	}

	public String editCD() {
		CD cd = getCds().getRowData();
		title = cd.getTitle();
		artist = cd.getArtist();
		price = cd.getPrice();
		editMode = true;
		rowIndex = getCds().getRowIndex();
		return "success";
	}

	public String updateCD() {
		CD cd = cds.get(rowIndex);
		cd.setArtist(artist);
		cd.setPrice(price);
		cd.setTitle(title);
		editMode = false;
		rowIndex = -1;
		return "success";
	}

	{
		// instance initializer to generate some sample data
		cds.add(new CD("Scarecrow", "Garth Brooks", 15.89f));
		cds.add(new CD("Downward Spiral", "NIN", 19.89f));
		cds.add(new CD("Meat is Murder", "Smiths", 12.89f));
		cds.add(new CD("Great Big Sea", "Great Big Sea", 8.39f));
	}

	/**
	 * @return Returns the editMode.
	 */
	public boolean isEditMode() {
		return editMode;
	}

	/**
	 * @param editMode The editMode to set.
	 */
	public void setEditMode(boolean ieditMode) {
		editMode = ieditMode;
	}

	/**
	 * @return Returns the rowIndex.
	 */
	public int getRowIndex() {
		return rowIndex;
	}

	/**
	 * @param rowIndex The rowIndex to set.
	 */
	public void setRowIndex(int irowIndex) {
		rowIndex = irowIndex;
	}
}
